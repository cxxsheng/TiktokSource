package kotlin.jvm.internal;

import X.C11N9;
import X.C12HM;
import X.C1884340z1h;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C1EWE;
import X.C826890WPc;
import X.InterfaceC19541111Qo;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.AiPushLimitManager;
import com.bytedance.android.gamecp.business.GamePromoteManager;
import com.bytedance.android.gamecp.business.download.ai.AiPushPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiPushPredictorMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS52S0001000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0001000_39(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0001000_39 aLambdaS52S0001000_39, Object obj) {
        ((C12HM) obj).LIZ.LJ = aLambdaS52S0001000_39.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0001000_39 aLambdaS52S0001000_39, Object obj) {
        ((C12HM) obj).LIZ.LJIILJJIL = aLambdaS52S0001000_39.i0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0001000_39 aLambdaS52S0001000_39, Object obj) throws JSONException {
        if (C1884340z1h.LIZ.getValue().LIZJ()) {
            Lambda lambda = GamePromoteManager.LIZ;
            final int i = aLambdaS52S0001000_39.i0;
            final Set<String> stringSet = ((Keva) GamePromoteManager.LJI.getValue()).getStringSet("gamecp.install_fail_tips_new", new LinkedHashSet());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applySendInstallFailPushByArray gameIDArray =");
            sb.append(stringSet);
            sb.append(' ');
            C1EWE.LIZIZ(4, "GamePromoteManager", StringBuilderCache.release(sb));
            if (stringSet.isEmpty()) {
                C1EWE.LIZIZ(6, "GamePromoteManager", "applySendInstallFailPushByArray gameIDArray is empty. ");
            } else {
                C19540711Qk.LIZ.LJ(HostProxy.getHostService().getHostContext().getAppContext(), "download_finished", new C11N9() { // from class: X.11ST
                    @Override // X.C11N9
                    public final void LIZ(JSONObject jSONObject) {
                        Lambda lambda2 = GamePromoteManager.LIZ;
                        if (HostProxy.getHostService().getHostContext().isLocalTest()) {
                            GameCPLogger.LIZJ("push", "getOriginalData ");
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
                    @Override // X.C11N9
                    public final void LIZIZ(List<C19545211Sd> downloadList) {
                        Object obj2;
                        Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Set<String> set = stringSet;
                        for (C19545211Sd c19545211Sd : downloadList) {
                            if (set.contains(c19545211Sd.LJIIJ)) {
                                if (!C19545111Sc.LIZIZ(c19545211Sd.LJJLIIIJJIZ)) {
                                    arrayList.add(c19545211Sd);
                                } else {
                                    arrayList2.add(c19545211Sd);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Set<String> set2 = stringSet;
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                set2.remove(((C19545211Sd) it.next()).LJIIJ);
                            }
                            ((Keva) GamePromoteManager.LJI.getValue()).storeStringSet("gamecp.install_fail_tips_new", stringSet);
                        }
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        Lambda lambda2 = GamePromoteManager.LIZ;
                        int i2 = i;
                        if (GamePromoteManager.LIZ == null) {
                            GamePromoteManager.LIZ = new ALambdaS976S0100000_39(arrayList, (List<C19545211Sd>) 1);
                        }
                        try {
                            JSONArray jSONArray = new JSONArray();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                C19545211Sd c19545211Sd2 = (C19545211Sd) it2.next();
                                JSONArray jSONArray2 = new JSONArray();
                                List<String> list = c19545211Sd2.LJIIJJI;
                                if (list != null) {
                                    Iterator<String> it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        jSONArray2.put(it3.next());
                                    }
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.putOpt("type", "push");
                                jSONObject.putOpt("android_package_size", String.valueOf(c19545211Sd2.LJJLIIIJ));
                                jSONObject.putOpt("tags", jSONArray2);
                                jSONObject.putOpt("name", c19545211Sd2.LJJJJZI);
                                jSONObject.putOpt("id", c19545211Sd2.LJIIJ);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.putOpt("game_info", jSONObject);
                                jSONArray.put(jSONObject2);
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.putOpt("games", jSONArray);
                            jSONObject3.putOpt("ab_params", C1884340z1h.LIZ.getValue().LJIIIIZZ());
                            Result.m1866constructorimpl(jSONObject3);
                            obj2 = jSONObject3;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam51", "con1restjbar", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj2 = objCreateFailure;
                        }
                        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj2);
                        Object obj3 = obj2;
                        if (zM1872isFailureimpl) {
                            obj3 = null;
                        }
                        ?? r0 = GamePromoteManager.LIZ;
                        Intrinsics.checkNotNull(r0);
                        AiPushPredictor.LIZIZ(i2, (JSONObject) obj3, r0);
                    }
                });
            }
        } else {
            Lambda lambda2 = GamePromoteManager.LIZ;
            final int i2 = aLambdaS52S0001000_39.i0;
            String string = C826890WPc.LIZIZ().getString("gamecp.install_fail_tips", "");
            if (TextUtils.isEmpty(string) || (string != null && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "_", false, 2, (Object) null))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applySendInstallFailPush installTipsRecord is_empty or not contain _:");
                sb2.append(string);
                GameCPLogger.LIZIZ("GamePromoteManager", StringBuilderCache.release(sb2));
            } else {
                Intrinsics.checkNotNull(string);
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() < 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("applySendInstallFailPush params size < 3 :");
                    sb3.append(listSplit$default);
                    GameCPLogger.LIZIZ("GamePromoteManager", StringBuilderCache.release(sb3));
                } else {
                    AiPushPredictorMonitor.LIZ(i2, AiPushPredictorMonitor.Status.START, null, null, null, null, 60);
                    final String str = (String) listSplit$default.get(1);
                    C19540711Qk.LIZ.LJI(HostProxy.getHostService().getHostContext().getAppContext(), str, new InterfaceC19541111Qo<C19545211Sd>() { // from class: X.11SS
                        /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object, kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
                        /* JADX WARN: Type inference failed for: r0v31, types: [com.bytedance.android.gamecp.business.GamePromoteManager$checkDisplayFrequency$1, kotlin.jvm.internal.Lambda] */
                        @Override // X.InterfaceC19541111Qo
                        public final void onResult(C19545211Sd c19545211Sd) {
                            final String str2;
                            Object objCreateFailure;
                            final C19545211Sd c19545211Sd2 = c19545211Sd;
                            if (c19545211Sd2 != null) {
                                if (C19545111Sc.LIZIZ(c19545211Sd2.LJJLIIIJJIZ)) {
                                    C826890WPc.LIZ().remove("gamecp.install_fail_tips").apply();
                                    AiPushPredictorMonitor.LIZ(i2, AiPushPredictorMonitor.Status.FAIL, "installation_after_killing_process", null, str, null, 40);
                                    GameCPLogger.LIZIZ("GamePromoteManager", "hasDownloadRecord 兜底，杀进程后完成安装");
                                    return;
                                }
                                Lambda lambda3 = GamePromoteManager.LIZ;
                                final String str3 = str;
                                int i3 = i2;
                                if (TextUtils.isEmpty(c19545211Sd2.LJII)) {
                                    str2 = "0";
                                } else {
                                    str2 = c19545211Sd2.LJII;
                                }
                                if (C1884340z1h.LIZ.getValue().LIZIZ()) {
                                    if (GamePromoteManager.LIZ == null) {
                                        GamePromoteManager.LIZ = new Function2<Boolean, String, Unit>() { // from class: com.bytedance.android.gamecp.business.GamePromoteManager$checkDisplayFrequency$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str4) {
                                                boolean zBooleanValue = bool.booleanValue();
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("Ai push 收到回调 result=");
                                                sb4.append(zBooleanValue);
                                                sb4.append(",gameID =");
                                                sb4.append(str4);
                                                GameCPLogger.LIZJ("GamePromoteManager", StringBuilderCache.release(sb4));
                                                if (!C1884340z1h.LIZ.getValue().LJIIJJI() || zBooleanValue) {
                                                    Lambda lambda4 = GamePromoteManager.LIZ;
                                                    String str5 = str3;
                                                    C19545211Sd c19545211Sd3 = c19545211Sd2;
                                                    long j = c19545211Sd3.LJIIL;
                                                    String str6 = c19545211Sd3.LJIIIIZZ;
                                                    String str7 = c19545211Sd3.LJIIZILJ;
                                                    String str8 = str2;
                                                    Intrinsics.checkNotNull(str8);
                                                    GamePromoteManager.LIZ(str5, str6, str7, j, Long.parseLong(str8), c19545211Sd2.LJJLIIIJJIZ);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                    }
                                    try {
                                        JSONArray jSONArray = new JSONArray();
                                        List<String> list = c19545211Sd2.LJIIJJI;
                                        if (list != null) {
                                            Iterator<String> it = list.iterator();
                                            while (it.hasNext()) {
                                                jSONArray.put(it.next());
                                            }
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.putOpt("type", "push");
                                        jSONObject.putOpt("android_package_size", String.valueOf(c19545211Sd2.LJJLIIIJ));
                                        jSONObject.putOpt("tags", jSONArray);
                                        jSONObject.putOpt("name", c19545211Sd2.LJJJJZI);
                                        jSONObject.putOpt("id", c19545211Sd2.LJIIJ);
                                        JSONArray jSONArray2 = new JSONArray();
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.putOpt("game_info", jSONObject);
                                        objCreateFailure = new JSONObject().putOpt("games", jSONArray2.put(jSONObject2));
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam51", "con1restj", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = null;
                                    }
                                    ?? r0 = GamePromoteManager.LIZ;
                                    Intrinsics.checkNotNull(r0);
                                    AiPushPredictor.LIZIZ(i3, (JSONObject) objCreateFailure, r0);
                                    return;
                                }
                                if (AiPushLimitManager.LIZIZ(i3)) {
                                    long j = c19545211Sd2.LJIIL;
                                    String str4 = c19545211Sd2.LJIIIIZZ;
                                    String str5 = c19545211Sd2.LJIIZILJ;
                                    Intrinsics.checkNotNull(str2);
                                    GamePromoteManager.LIZ(str3, str4, str5, j, Long.parseLong(str2), c19545211Sd2.LJJLIIIJJIZ);
                                    return;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("passive sense =");
                                sb4.append(i3);
                                sb4.append(" exceeded the limit");
                                GameCPLogger.LIZJ("GamePromoteManager", StringBuilderCache.release(sb4));
                                return;
                            }
                            AiPushPredictorMonitor.LIZ(i2, AiPushPredictorMonitor.Status.FAIL, "no_download_record", null, str, null, 40);
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }
}
