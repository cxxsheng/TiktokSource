package com.ss.android.ugc.aweme.feed.digg;

import X.C1532150pre;
import X.C20275314Ey;
import X.C21610719b4;
import X.C21612119bI;
import X.InterfaceC197306121l;
import android.util.Pair;
import bolts.Task;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.digg.InteractionLikeAlienationOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.DiggLottie;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DiggAlienationResManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class ResType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResType[] $VALUES;
        public static final ResType DOUBLE_DIGG;
        public static final ResType ICON_DIGG;

        public static EnumEntries<ResType> getEntries() {
            return $ENTRIES;
        }

        public static ResType[] values() {
            return (ResType[]) $VALUES.clone();
        }

        static {
            ResType resType = new ResType("ICON_DIGG", 0);
            ICON_DIGG = resType;
            ResType resType2 = new ResType("DOUBLE_DIGG", 1);
            DOUBLE_DIGG = resType2;
            ResType[] resTypeArr = {resType, resType2};
            $VALUES = resTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resTypeArr);
        }

        public static ResType valueOf(String str) {
            return (ResType) Enum.valueOf(ResType.class, str);
        }

        public ResType(String str, int i) {
        }
    }

    public static boolean LIZ(ResType resType) {
        Intrinsics.checkNotNullParameter(resType, "resType");
        int i = C20275314Ey.LIZ[resType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return GeckoUtils.checkIsExists("double_click_lottie_resource");
            }
            throw new NoWhenBranchMatchedException();
        }
        return GeckoUtils.checkIsExists("digg_style_resource");
    }

    public static void LIZIZ(String str, final C21612119bI c21612119bI) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try load digg alienation res: channel = ");
        sb.append(str);
        C21610719b4.LIZ(StringBuilderCache.release(sb));
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(2);
        optionCheckUpdateParams.setLazyUpdate(true);
        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.121k
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                c21612119bI.LIZ("local newest", true);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                c21612119bI.LIZ("check server version fail", false);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                c21612119bI.LIZ("check server version success", false);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                c21612119bI.LIZ("update fail", false);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                c21612119bI.LIZ("update success", true);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
                c21612119bI.LIZ("check request intercept", false);
            }
        });
        String strLIZ = C1532150pre.LJ.LIZ();
        GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
        if (geckoClientFromRegister != null) {
            geckoClientFromRegister.checkUpdateMulti("default", MapsKt__MapsJVMKt.mapOf(new kotlin.Pair(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(str)))), optionCheckUpdateParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19bI] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19bI] */
    public static void LIZJ(final String str, List list) {
        DiggLottie diggLottie;
        final String str2;
        String str3;
        if (InteractionLikeAlienationOptExp.LIZ() && list != null) {
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (!z) {
                    if (aweme != null) {
                        str3 = aweme.diggBtnType;
                    } else {
                        str3 = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str3)) {
                        final String str4 = "digg_style_resource";
                        LIZIZ("digg_style_resource", new InterfaceC197306121l() { // from class: X.19bI
                            @Override // X.InterfaceC197306121l
                            public final void LIZ(final String str5, final boolean z2) {
                                String str6 = str4;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("load res call back [");
                                sb.append(str6);
                                sb.append("], isSuccess = ");
                                sb.append(z2);
                                sb.append(", reason = ");
                                sb.append(str5);
                                C21610719b4.LIZ(StringBuilderCache.release(sb));
                                final String channel = str4;
                                final String str7 = str;
                                Intrinsics.checkNotNullParameter(channel, "channel");
                                if (InteractionLikeAlienationOptExp.LIZ()) {
                                    Task.callInBackground(new Callable() { // from class: X.0KtC
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() throws JSONException {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("channel", channel);
                                            String str8 = str7;
                                            String str9 = "";
                                            if (str8 == null) {
                                                str8 = "";
                                            }
                                            jSONObject.put("enter_from", str8);
                                            jSONObject.put("status", C427220GiL.LIZ(z2));
                                            String str10 = str5;
                                            if (str10 != null) {
                                                str9 = str10;
                                            }
                                            jSONObject.put("error_msg", str9);
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("digg_alienation_res_request", jSONObject, "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "mobEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                                            return Unit.INSTANCE;
                                        }
                                    });
                                }
                            }
                        });
                        z = true;
                    }
                }
                if (aweme != null && (diggLottie = aweme.diggLottie) != null && (str2 = diggLottie.lottieId) != null) {
                    LIZIZ(str2, new InterfaceC197306121l() { // from class: X.19bI
                        @Override // X.InterfaceC197306121l
                        public final void LIZ(final String str5, final boolean z2) {
                            String str6 = str2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load res call back [");
                            sb.append(str6);
                            sb.append("], isSuccess = ");
                            sb.append(z2);
                            sb.append(", reason = ");
                            sb.append(str5);
                            C21610719b4.LIZ(StringBuilderCache.release(sb));
                            final String channel = str2;
                            final String str7 = str;
                            Intrinsics.checkNotNullParameter(channel, "channel");
                            if (InteractionLikeAlienationOptExp.LIZ()) {
                                Task.callInBackground(new Callable() { // from class: X.0KtC
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() throws JSONException {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("channel", channel);
                                        String str8 = str7;
                                        String str9 = "";
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        jSONObject.put("enter_from", str8);
                                        jSONObject.put("status", C427220GiL.LIZ(z2));
                                        String str10 = str5;
                                        if (str10 != null) {
                                            str9 = str10;
                                        }
                                        jSONObject.put("error_msg", str9);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("digg_alienation_res_request", jSONObject, "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "com.ss.android.ugc.aweme.feed.widget.helper.MonitorDynamicLikeAnimHelper", "mobEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }
    }
}
