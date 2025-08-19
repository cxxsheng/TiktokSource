package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1216030hdm;
import X.C1166420gLl;
import X.C1216400heN;
import X.C600602Ft;
import X.C897090Z1c;
import X.InterfaceC1216040hdn;
import X.InterfaceC1216060hdp;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XPlayMusicMethod;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.search.music.MusicEventLogger;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class XPlayMusicMethod extends AbstractC1216030hdm implements StatefulMethod, ByteXGenericLifecycleObserver {
    public static long g = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 212));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 213));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 214));
    public final String f = "playMusic";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod
    public final String getName() {
        return this.f;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.e.getValue();
        if (musicPlayHelper != null) {
            musicPlayHelper.ql1();
        }
        super.release();
    }

    public final Music LIZJ(String str, Map<String, ? extends Object> map) {
        String str2;
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), str, new TypeToken<MDMusic>() { // from class: X.0hdo
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        Music music = (Music) objFromJson;
        Lazy lazy = SearchTools.LIZ;
        Object objLIZ = C600602Ft.LIZ(map, "id");
        if (!(objLIZ instanceof String) || (str2 = (String) objLIZ) == null) {
            str2 = "0";
        }
        music.setId(SearchTools.LJIL(str2, 0L));
        return music;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1216040hdn params = (InterfaceC1216040hdn) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            String strOptString = params.toJSON().optString("music");
            Map<String, Object> music_extra = params.getMusic_extra();
            Map<String, Object> log_extra = params.getLog_extra();
            if (music_extra != null) {
                Intrinsics.checkNotNull(strOptString);
                LIZLLL(LIZJ(strOptString, music_extra), music_extra, log_extra);
            }
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1216060hdp.class)), null, 2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xpl8", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "XPlayMusicMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final Music music, final Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Object obj;
        Integer num;
        int iIntValue;
        boolean zBooleanValue;
        String str;
        String str2;
        FragmentActivity fragmentActivity;
        String string;
        String str3;
        Boolean bool;
        MusicPlayHelper musicPlayHelper = (MusicPlayHelper) this.e.getValue();
        if (musicPlayHelper == null) {
            return;
        }
        Integer intOrNull = null;
        if (map2 != null) {
            obj = map2.get("music_type");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Object objLIZ = C600602Ft.LIZ(map, "playBackground");
        if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object objLIZ2 = C600602Ft.LIZ(map, "enter_from");
        if (objLIZ2 instanceof String) {
            str = (String) objLIZ2;
        } else {
            str = null;
        }
        String str4 = "";
        if (str == null) {
            str = "";
        }
        Object objLIZ3 = C600602Ft.LIZ(map, "search_id");
        if (!(objLIZ3 instanceof String) || (str2 = (String) objLIZ3) == null) {
            str2 = "";
        }
        Object objLIZ4 = C600602Ft.LIZ(map, "search_result_id");
        if ((objLIZ4 instanceof String) && (str3 = (String) objLIZ4) != null) {
            str4 = str3;
        }
        if (!musicPlayHelper.ll1(music.getId()) && !musicPlayHelper.kl1(music.getId())) {
            Pair<Integer, Long> value = musicPlayHelper.b.getValue();
            if (value != null && value.getFirst().intValue() != 3) {
                musicPlayHelper.sl1();
            }
            Context context = (Context) this.c.getValue();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                final MusicEventLogger musicEventLogger = new MusicEventLogger(music, TypeIntrinsics.asMutableMap(map2));
                Observer<Pair<? extends Integer, ? extends Long>> observer = new Observer<Pair<? extends Integer, ? extends Long>>(this, music, map, musicEventLogger) { // from class: X.0hdk
                    public final Music a;
                    public final Map<String, Object> b;
                    public final MusicEventLogger c;
                    public final /* synthetic */ XPlayMusicMethod d;

                    public final void LIZ(String str5) throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id_str", str5);
                        jSONObject.put("music_extra", C600602Ft.LIZIZ(this.b));
                        EventBusWrapper.post(new C786990UnG("playMusicEnd", jSONObject));
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) throws JSONException {
                        Pair pair = (Pair) obj2;
                        if (pair != null) {
                            XPlayMusicMethod xPlayMusicMethod = this.d;
                            long id = this.a.getId();
                            if (((Number) pair.getSecond()).longValue() == -1) {
                                LIZ(String.valueOf(((Number) pair.getSecond()).longValue()));
                                XPlayMusicMethod.g = -1L;
                                MusicPlayHelper musicPlayHelper2 = (MusicPlayHelper) xPlayMusicMethod.e.getValue();
                                if (musicPlayHelper2 != null) {
                                    Observer<Pair<Integer, Long>> observer2 = musicPlayHelper2.y.get(id);
                                    if (observer2 != null) {
                                        musicPlayHelper2.rl1(observer2);
                                    }
                                    musicPlayHelper2.y.remove(id);
                                }
                            }
                            if (((Number) pair.getSecond()).longValue() == this.a.getId()) {
                                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                                String str5 = "";
                                if (iIntValue2 != 0) {
                                    if (iIntValue2 != 1) {
                                        if (iIntValue2 != 2) {
                                            if (iIntValue2 == 3) {
                                                if (XPlayMusicMethod.g != id) {
                                                    MusicEventLogger musicEventLogger2 = this.c;
                                                    C1216070hdq c1216070hdq = musicEventLogger2.LIZLLL;
                                                    c1216070hdq.getClass();
                                                    long jCurrentTimeMillis = System.currentTimeMillis() - c1216070hdq.LIZ;
                                                    if (10 <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000) {
                                                        c1216070hdq.LIZIZ = jCurrentTimeMillis;
                                                    } else {
                                                        c1216070hdq.LIZ = 0L;
                                                        c1216070hdq.LIZIZ = 0L;
                                                    }
                                                    musicEventLogger2.LIZIZ();
                                                    String mid = this.a.getMid();
                                                    if (mid != null) {
                                                        str5 = mid;
                                                    }
                                                    LIZ(str5);
                                                    return;
                                                }
                                                XPlayMusicMethod.g = -1L;
                                                return;
                                            }
                                            return;
                                        }
                                        String mid2 = this.a.getMid();
                                        if (mid2 != null) {
                                            str5 = mid2;
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("id_str", str5);
                                        jSONObject.put("music_extra", C600602Ft.LIZIZ(this.b));
                                        EventBusWrapper.post(new C786990UnG("playMusicStart", jSONObject));
                                        EventBusWrapper.post(new Object() { // from class: X.0YbW
                                        });
                                        C1216070hdq c1216070hdq2 = this.c.LIZLLL;
                                        c1216070hdq2.getClass();
                                        c1216070hdq2.LIZ = System.currentTimeMillis();
                                        return;
                                    }
                                    String mid3 = this.a.getMid();
                                    if (mid3 != null) {
                                        str5 = mid3;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("id_str", str5);
                                    jSONObject2.put("music_extra", C600602Ft.LIZIZ(this.b));
                                    EventBusWrapper.post(new C786990UnG("playMusicLoading", jSONObject2));
                                    return;
                                }
                                MusicEventLogger musicEventLogger3 = this.c;
                                C1216070hdq c1216070hdq3 = musicEventLogger3.LIZLLL;
                                c1216070hdq3.getClass();
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - c1216070hdq3.LIZ;
                                if (10 <= jCurrentTimeMillis2 && jCurrentTimeMillis2 < 86400000) {
                                    c1216070hdq3.LIZIZ = jCurrentTimeMillis2;
                                } else {
                                    c1216070hdq3.LIZ = 0L;
                                    c1216070hdq3.LIZIZ = 0L;
                                }
                                musicEventLogger3.LIZIZ();
                                String mid4 = this.a.getMid();
                                if (mid4 != null) {
                                    str5 = mid4;
                                }
                                LIZ(str5);
                                XPlayMusicMethod.g = id;
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(music, "mMusic");
                        Intrinsics.checkNotNullParameter(map, "mMusicExtra");
                        Intrinsics.checkNotNullParameter(musicEventLogger, "mMusicEventLogger");
                        this.d = this;
                        this.a = music;
                        this.b = map;
                        this.c = musicEventLogger;
                    }
                };
                musicEventLogger.LIZ();
                long id = music.getId();
                musicPlayHelper.ql1();
                musicPlayHelper.Yk1(fragmentActivity, observer);
                musicPlayHelper.y.append(id, observer);
                Object obj2 = map.get("sessionId");
                if (obj2 != null && (string = obj2.toString()) != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string);
                }
                musicPlayHelper.f9400m = intOrNull;
                MusicPlayHelper.ol1(musicPlayHelper, fragmentActivity, music, zBooleanValue, PlayMode.SINGLE_LOOP, new C1216400heN(0, str, true, str2, str4, "full_song_player", str, (String) null, (JSONObject) null, 896), true, 32);
                if (iIntValue != 0 && iIntValue != 2) {
                    return;
                }
                Context context2 = (Context) this.c.getValue();
                if (!(context2 instanceof FragmentActivity) || context2 == null) {
                    return;
                }
                EventBusWrapper.post(new C897090Z1c(false, context2.hashCode()));
                return;
            }
            return;
        }
        musicPlayHelper.ul1(false, false);
    }
}
