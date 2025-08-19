package com.dispatchersdk.dispatch;

import X.AbstractC445140HQv;
import X.C443350HJy;
import X.C443560HKt;
import X.C445030HQk;
import X.C445050HQm;
import X.C445060HQn;
import X.C445100HQr;
import X.InterfaceC445070HQo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class URLDispatcher {
    public static final String TAG = "URLDispatcher";
    public static volatile URLDispatcher mInstance;
    public boolean hasSetTNCDepend;
    public volatile InterfaceC445070HQo mTNCDepend;
    public final String LOGTYPE = "tt_dispatcher_sdk";
    public AtomicBoolean mDispatcherEnabled = new AtomicBoolean(true);
    public long mDispatchActionEpoch = 0;
    public List<AbstractC445140HQv> mDispatchActions = new ArrayList();
    public final ReentrantReadWriteLock mDispatchActionslock = new ReentrantReadWriteLock();

    public InterfaceC445070HQo getTNCDepend() {
        return this.mTNCDepend;
    }

    public static URLDispatcher inst() {
        if (mInstance == null) {
            synchronized (URLDispatcher.class) {
                if (mInstance == null) {
                    mInstance = new URLDispatcher();
                }
            }
        }
        return mInstance;
    }

    private long parseUTCTimeToLocal(String str) throws ParseException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("utcTime ");
        sb.append(str);
        StringBuilderCache.release(sb);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        long time = 0;
        try {
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                time = date.getTime();
                return time;
            }
        } catch (ParseException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return time;
    }

    public void onServerConfigChanged(JSONObject jSONObject) throws ParseException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("ttnet_url_dispatcher_enabled", -1);
        if (iOptInt >= 0) {
            AtomicBoolean atomicBoolean = this.mDispatcherEnabled;
            boolean z = true;
            if (iOptInt != 1) {
                z = false;
            }
            atomicBoolean.set(z);
        }
        long jOptInt = jSONObjectOptJSONObject.optInt("ttnet_dispatch_actions_epoch");
        if (jOptInt == this.mDispatchActionEpoch) {
            return;
        }
        this.mDispatchActionEpoch = jOptInt;
        this.mDispatchActionslock.writeLock().lock();
        this.mDispatchActions.clear();
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ttnet_dispatch_actions");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    parseAction(jSONObjectOptJSONObject2);
                }
            }
        }
        if (!this.mDispatchActions.isEmpty()) {
            Collections.sort(this.mDispatchActions, new Comparator<AbstractC445140HQv>() { // from class: X.0HQq
                @Override // java.util.Comparator
                public final int compare(AbstractC445140HQv abstractC445140HQv, AbstractC445140HQv abstractC445140HQv2) {
                    if (abstractC445140HQv.LJIIIIZZ < abstractC445140HQv2.LJIIIIZZ) {
                        return -1;
                    }
                    return 1;
                }
            });
        }
        this.mDispatchActionslock.writeLock().unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067 A[EDGE_INSN: B:33:0x0067->B:20:0x0067 BREAK  A[LOOP:0: B:3:0x001a->B:34:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[LOOP:0: B:3:0x001a->B:34:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private X.C445100HQr doDispatch(java.lang.String r13) throws org.json.JSONException {
        /*
            r12 = this;
            X.0HQr r5 = new X.0HQr
            r5.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r12.mDispatchActionslock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.List<X.0HQv> r0 = r12.mDispatchActions
            java.util.Iterator r11 = r0.iterator()
            r4 = r13
        L1a:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L67
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "action url = "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r3 = r11.next()
            X.0HQv r3 = (X.AbstractC445140HQv) r3
            long r0 = r3.LJI
            r6 = 0
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 == 0) goto L57
            long r0 = r3.LJII
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 == 0) goto L57
            long r9 = java.lang.System.currentTimeMillis()
            long r6 = r3.LJI
            long r1 = r3.LJII
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L61
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 <= 0) goto L61
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 >= 0) goto L61
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L61
            java.lang.String r4 = r3.LIZ(r4, r8)
        L61:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L1a
        L67:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r12.mDispatchActionslock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le9
            r6.<init>()     // Catch: org.json.JSONException -> Le9
            java.lang.String r0 = "origin_url"
            r6.put(r0, r13)     // Catch: org.json.JSONException -> Le9
            java.lang.String r0 = "dispatched_url"
            r6.put(r0, r4)     // Catch: org.json.JSONException -> Le9
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: org.json.JSONException -> Le9
            r7.<init>()     // Catch: org.json.JSONException -> Le9
            java.util.Iterator r10 = r8.iterator()     // Catch: org.json.JSONException -> Le9
        L8e:
            boolean r0 = r10.hasNext()     // Catch: org.json.JSONException -> Le9
            if (r0 == 0) goto Lc4
            java.lang.Object r9 = r10.next()     // Catch: org.json.JSONException -> Le9
            X.0HQs r9 = (X.C445110HQs) r9     // Catch: org.json.JSONException -> Le9
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le9
            r8.<init>()     // Catch: org.json.JSONException -> Le9
            long r0 = r9.LIZIZ     // Catch: org.json.JSONException -> Le9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: org.json.JSONException -> Le9
            r3.add(r0)     // Catch: org.json.JSONException -> Le9
            java.lang.String r2 = "rule_id"
            long r0 = r9.LIZIZ     // Catch: org.json.JSONException -> Le9
            r8.put(r2, r0)     // Catch: org.json.JSONException -> Le9
            java.lang.String r1 = "service_name"
            java.lang.String r0 = r9.LIZ     // Catch: org.json.JSONException -> Le9
            r8.put(r1, r0)     // Catch: org.json.JSONException -> Le9
            java.lang.String r1 = "priority"
            int r0 = r9.LIZJ     // Catch: org.json.JSONException -> Le9
            r8.put(r1, r0)     // Catch: org.json.JSONException -> Le9
            r7.put(r8)     // Catch: org.json.JSONException -> Le9
            goto L8e
        Lc4:
            java.lang.String r0 = "action_info_list"
            r6.put(r0, r7)     // Catch: org.json.JSONException -> Le9
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le9
            r2.<init>()     // Catch: org.json.JSONException -> Le9
            java.lang.String r0 = "dispatch"
            r2.put(r0, r6)     // Catch: org.json.JSONException -> Le9
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le9
            r1.<init>()     // Catch: org.json.JSONException -> Le9
            java.lang.String r0 = "dispatchersdk"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> Le9
            X.0HQo r0 = r12.mTNCDepend     // Catch: org.json.JSONException -> Le9
            X.0HQm r0 = (X.C445050HQm) r0     // Catch: org.json.JSONException -> Le9
            X.1A3O r0 = r0.LIZ     // Catch: org.json.JSONException -> Le9
            X.0HQp r0 = r0.LIZ     // Catch: org.json.JSONException -> Le9
            r0.getClass()     // Catch: org.json.JSONException -> Le9
            goto Led
        Le9:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Led:
            r5.LIZIZ = r3
            r5.LIZ = r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dispatchersdk.dispatch.URLDispatcher.doDispatch(java.lang.String):X.0HQr");
    }

    private void parseAction(JSONObject jSONObject) throws ParseException {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        long uTCTimeToLocal;
        long uTCTimeToLocal2;
        AbstractC445140HQv abstractC445140HQv;
        String strOptString = jSONObject.optString("action");
        if (TextUtils.isEmpty(strOptString) || (iOptInt = jSONObject.optInt("act_priority", -1)) < 0 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("param")) == null) {
            return;
        }
        String strOptString2 = jSONObject.optString("lifecycle");
        if (!TextUtils.isEmpty(strOptString2)) {
            String[] strArrSplit = strOptString2.split(Constants.WAVE_SEPARATOR, 2);
            uTCTimeToLocal = parseUTCTimeToLocal(strArrSplit[0]);
            uTCTimeToLocal2 = parseUTCTimeToLocal(strArrSplit[1]);
        } else {
            uTCTimeToLocal = 0;
            uTCTimeToLocal2 = 0;
        }
        long jOptInt = jSONObject.optInt("rule_id");
        if (strOptString.equals("tc")) {
            abstractC445140HQv = new AbstractC445140HQv() { // from class: X.0HQu
                public String LJIIJJI;
                public String LJIIL;
                public String LJIILIIL;
                public String LJIILJJIL;
                public String LJIILL;
                public String LJIILLIIL;
                public boolean LJIIZILJ;
                public int LJIJ = 100;
                public boolean LJIJI;

                @Override // X.AbstractC445140HQv
                public final void LIZJ(JSONObject jSONObject2) {
                    boolean z;
                    LIZLLL(jSONObject2);
                    this.LJIILL = jSONObject2.optString("service_name");
                    this.LJIIJJI = jSONObject2.optString("scheme_replace");
                    this.LJIIL = jSONObject2.optString("host_replace");
                    this.LJIILIIL = jSONObject2.optString("path_replace");
                    this.LJIILLIIL = jSONObject2.optString("url_contain");
                    this.LJIILJJIL = jSONObject2.optString("replace");
                    if (jSONObject2.optInt("drop") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LJIIZILJ = z;
                    int iOptInt2 = jSONObject2.optInt("possibility", 100);
                    if (iOptInt2 >= 0 && iOptInt2 <= 100) {
                        this.LJIJ = iOptInt2;
                    }
                    if ((((ArrayList) this.LIZIZ).isEmpty() && ((ArrayList) this.LIZJ).isEmpty() && ((ArrayList) this.LIZLLL).isEmpty() && ((ArrayList) this.LJ).isEmpty() && ((ArrayList) this.LJFF).isEmpty()) || (!this.LJIIZILJ && this.LJIIJJI.isEmpty() && this.LJIIL.isEmpty() && this.LJIILIIL.isEmpty() && this.LJIILJJIL.isEmpty())) {
                        this.LJIJI = true;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0137  */
                @Override // X.AbstractC445140HQv
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String LIZ(java.lang.String r7, java.util.List<X.C445110HQs> r8) {
                    /*
                        Method dump skipped, instructions count: 314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C445130HQu.LIZ(java.lang.String, java.util.List):java.lang.String");
                }
            };
        } else {
            abstractC445140HQv = null;
        }
        if (strOptString.equals("dispatch")) {
            abstractC445140HQv = new AbstractC445140HQv() { // from class: X.0HQt
                public String LJIIJJI;
                public C8216032t LJIIL;

                @Override // X.AbstractC445140HQv
                public final void LIZJ(JSONObject jSONObject2) {
                    LIZLLL(jSONObject2);
                    String strOptString3 = jSONObject2.optString("service_name");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        this.LJIIJJI = strOptString3;
                    }
                    int iOptInt2 = jSONObject2.optInt("dispatch_strategy");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("strategy_info");
                    C8216032t c8216032t = null;
                    if (jSONObjectOptJSONObject2 == null) {
                        this.LJIIL = null;
                        return;
                    }
                    if (iOptInt2 != 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dispatch strategy ");
                        sb.append(iOptInt2);
                        sb.append(" is not supported;");
                        StringBuilderCache.release(sb);
                    } else {
                        c8216032t = new C8216032t(jSONObjectOptJSONObject2);
                    }
                    this.LJIIL = c8216032t;
                }

                @Override // X.AbstractC445140HQv
                public final String LIZ(String str, List<C445110HQs> list) {
                    C8216032t c8216032t;
                    Uri uri = Uri.parse(str);
                    if (uri.getHost() != null && LIZIZ(uri) && (c8216032t = this.LJIIL) != null) {
                        String host = uri.getHost();
                        String string = uri.toString();
                        String str2 = (String) ((HashMap) c8216032t.LIZIZ).get(host);
                        if (!TextUtils.isEmpty(str2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("replace host ");
                            sb.append(str2);
                            sb.append(" for ");
                            sb.append(host);
                            StringBuilderCache.release(sb);
                            string = string.replaceFirst(host, str2);
                        }
                        if (!string.equals(str)) {
                            C445110HQs c445110HQs = new C445110HQs();
                            c445110HQs.LIZIZ = this.LJIIIZ;
                            c445110HQs.LIZ = this.LJIIJJI;
                            c445110HQs.LIZJ = this.LJIIIIZZ;
                            ((ArrayList) list).add(c445110HQs);
                        }
                        return string;
                    }
                    return str;
                }
            };
        } else if (abstractC445140HQv == null) {
            return;
        }
        abstractC445140HQv.LIZJ(jSONObjectOptJSONObject);
        abstractC445140HQv.LJI = uTCTimeToLocal;
        abstractC445140HQv.LJII = uTCTimeToLocal2;
        abstractC445140HQv.LJIIIZ = jOptInt;
        abstractC445140HQv.LJIIIIZZ = iOptInt;
        this.mDispatchActions.add(abstractC445140HQv);
    }

    public C445100HQr getDispatchResultForUrl(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDispatchResultForUrl: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        Pattern pattern = C443350HJy.LIZ;
        if (!TextUtils.isEmpty(str) && str != null) {
            if (str.length() <= 7 || !str.substring(0, 8).equalsIgnoreCase("https://")) {
                if (str != null) {
                    if (str.length() <= 6 || !str.substring(0, 7).equalsIgnoreCase("http://")) {
                        if (str != null) {
                            if ((str.length() <= 5 || !str.substring(0, 6).equalsIgnoreCase("wss://")) && (str.length() <= 4 || !str.substring(0, 5).equalsIgnoreCase("ws://"))) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                } else {
                    return null;
                }
            }
            try {
                if (C443350HJy.LIZ.matcher(str).matches()) {
                    if (!this.mDispatcherEnabled.get()) {
                        C445100HQr c445100HQr = new C445100HQr();
                        c445100HQr.LIZ = str;
                        ((ArrayList) c445100HQr.LIZIZ).clear();
                        return c445100HQr;
                    }
                    if (C445030HQk.LJIIIZ == null) {
                        synchronized (C445030HQk.class) {
                            if (C445030HQk.LJIIIZ == null) {
                                C445030HQk.LJIIIZ = new C445030HQk();
                            }
                        }
                    }
                    C445030HQk.LJIIIZ.LJ(0);
                    return doDispatch(str);
                }
                return null;
            } catch (IllegalArgumentException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public void setTNCDepend(InterfaceC445070HQo interfaceC445070HQo) {
        if (this.hasSetTNCDepend) {
            return;
        }
        if (interfaceC445070HQo != null) {
            C445050HQm c445050HQm = (C445050HQm) interfaceC445070HQo;
            c445050HQm.LIZ.LIZ.getClass();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.getApplicationContext() != null) {
                c445050HQm.LIZ.LIZ.getClass();
                String[] strArr = C443560HKt.LIZIZ;
                c445050HQm.LIZ.LIZ.getClass();
                if (strArr.length != 0) {
                    c445050HQm.LIZ.LIZ.getClass();
                    if (String.valueOf(appContextManager.getAppId()) != null) {
                        c445050HQm.LIZ.LIZ.getClass();
                        if (String.valueOf(appContextManager.getVersionCode()) != null) {
                            c445050HQm.LIZ.LIZ.getClass();
                            if (DeviceidManager.INSTANCE.tryGetDeviceId() != null) {
                                this.mTNCDepend = interfaceC445070HQo;
                                this.hasSetTNCDepend = true;
                                ((C445050HQm) this.mTNCDepend).LIZ.LIZ.getClass();
                                C445060HQn.LIZ = 6;
                                if (C445030HQk.LJIIIZ == null) {
                                    synchronized (C445030HQk.class) {
                                        if (C445030HQk.LJIIIZ == null) {
                                            C445030HQk.LJIIIZ = new C445030HQk();
                                        }
                                    }
                                }
                                C445030HQk.LJIIIZ.LJ(1);
                                return;
                            }
                        }
                    }
                }
            }
        }
        this.mTNCDepend = null;
        throw new IllegalArgumentException("you must set context, tnc domains, app id, app version, device id");
    }
}
