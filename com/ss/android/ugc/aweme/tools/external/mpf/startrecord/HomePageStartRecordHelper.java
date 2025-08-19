package com.ss.android.ugc.aweme.tools.external.mpf.startrecord;

import X.AbstractC21647719h2;
import X.C0VSS;
import X.C1144030fle;
import X.C1147150fqg;
import X.C1281390jLC;
import X.C1339020kq9;
import X.C1BQH;
import X.C21626919dg;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.main.experiment.PublishSpecialV2;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EffectGuideStruct;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.DyliteRedPacket;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS0S2700000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class HomePageStartRecordHelper {
    public static long LIZ;
    public static boolean LIZIZ;
    public static int LIZJ = -1;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(659));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0663 A[Catch: all -> 0x0674, TryCatch #0 {all -> 0x0674, blocks: (B:210:0x0656, B:212:0x0663, B:214:0x0670), top: B:339:0x0656 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0768  */
    /* JADX WARN: Type inference failed for: r1v186, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v188, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v193 */
    /* JADX WARN: Type inference failed for: r1v194 */
    /* JADX WARN: Type inference failed for: r1v195 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(java.lang.String r52, java.lang.String r53, long r54, com.ss.android.ugc.aweme.services.IExternalService r56, final androidx.fragment.app.Fragment r57, com.ss.android.ugc.aweme.feed.model.Aweme r58, final java.lang.String r59, X.C21626919dg r60, X.C1339020kq9 r61, final X.AbstractC21647719h2 r62, X.C1147150fqg r63) {
        /*
            Method dump skipped, instructions count: 2220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper.LJIIJ(java.lang.String, java.lang.String, long, com.ss.android.ugc.aweme.services.IExternalService, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, X.19dg, X.0kq9, X.19h2, X.0fqg):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJIIIIZZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054 A[PHI: r1
      0x0054: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:28:0x0051, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L50
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r5.aigcInfo
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.extra
        L9:
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r5.getStickerEntranceInfo()
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.extra
        L11:
            java.lang.String r3 = X.C0GY1.LIZJ(r1, r0)
            if (r5 == 0) goto L4c
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r5.getStickerEntranceInfo()
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r2 = X.C0GY1.LJI(r0)
            if (r2 != 0) goto L2d
        L23:
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r5.getStickerEntranceInfo()
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r2 = X.C0GY1.LJIILL(r0)
        L2d:
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r0 = r5.getStickerEntranceInfo()
            if (r0 == 0) goto L37
            java.lang.String r4 = X.C0GY1.LJFF(r0)
        L37:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r0 = "aigc_resource_type"
            r1.put(r0, r3)
            java.lang.String r0 = "aigc_ugc_tags"
            r1.put(r0, r2)
            java.lang.String r0 = "aigc_reference_image"
            r1.put(r0, r4)
            return r1
        L4c:
            r2 = r4
            if (r5 == 0) goto L37
            goto L2d
        L50:
            r1 = r4
            if (r5 == 0) goto L54
            goto L9
        L54:
            r0 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    public static String LJ(Aweme aweme) {
        String customizedPropInfo;
        String customizedPropInfo2;
        List listSplit$default;
        List list;
        Object obj = null;
        if (aweme != null) {
            customizedPropInfo = aweme.getCustomizedPropInfo();
        } else {
            customizedPropInfo = null;
        }
        if (!TextUtils.isEmpty(customizedPropInfo) && aweme != null && (customizedPropInfo2 = aweme.getCustomizedPropInfo()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) customizedPropInfo2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (list = CollectionsKt___CollectionsKt.toList(listSplit$default)) != null) {
            if (list.size() > 1) {
                obj = list.get(1);
            }
            String str = (String) obj;
            if ((str != null && str.length() == 0) || Intrinsics.areEqual(obj, "null")) {
                obj = list.get(0);
            }
        }
        return (String) obj;
    }

    public static String LJFF(C1339020kq9 c1339020kq9, Aweme aweme) {
        EffectGuideStruct effectGuide;
        String str = c1339020kq9.d;
        if (str != null) {
            return str;
        }
        if (aweme != null && aweme.isShowStickerGuide() && (effectGuide = aweme.getEffectGuide()) != null) {
            return effectGuide.effectId;
        }
        return null;
    }

    public static String LJI(Aweme aweme, C1339020kq9 c1339020kq9) {
        if (aweme == null || ((aweme.effectGuideV2 == null || !((Boolean) PublishSpecialV2.LIZ.getValue()).booleanValue() || c1339020kq9.d == null) && (aweme == null || !aweme.isShowStickerGuide() || aweme.getEffectGuide() == null || c1339020kq9.d == null))) {
            if (c1339020kq9.b) {
                return "fast_story_trigger";
            }
            if (!LJIIJJI(c1339020kq9, aweme)) {
                return null;
            }
        }
        return "fast_cross_trigger";
    }

    public static boolean LJIIJJI(C1339020kq9 c1339020kq9, Aweme aweme) {
        List<MvInfo> list;
        MvInfo mvInfo;
        MvInfo mvInfo2;
        String str;
        MvInfo mvInfo3;
        List<MvInfo> list2 = null;
        if (aweme != null) {
            list2 = aweme.mvInfo;
        }
        if (list2 == null || list2.isEmpty() || aweme == null || (list = aweme.mvInfo) == null || (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !mvInfo.enableAlienation || (mvInfo2 = c1339020kq9.e) == null || (str = mvInfo2.id) == null || StringsKt__StringsKt.isBlank(str) || (mvInfo3 = c1339020kq9.e) == null || Integer.valueOf(mvInfo3.mvType) == null) {
            return false;
        }
        return true;
    }

    public static void LIZ(RecordConfig.Builder builder, Aweme aweme, C1147150fqg c1147150fqg) {
        String stickerIDs;
        builder.taskId(c1147150fqg.a);
        builder.taskName(c1147150fqg.b);
        builder.challengeTaskKey(c1147150fqg.c);
        builder.shootWay(c1147150fqg.d);
        if (aweme == null || (stickerIDs = aweme.getStickerIDs()) == null) {
            stickerIDs = "";
        }
        builder.sticker(stickerIDs);
        builder.activityExtraJsonContent(c1147150fqg.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_publish_toast_resp", 1).storeInt("toast_total_showed_times", 0);
    }

    public static void LIZIZ(BizDataCompat bizDataCompat, Aweme aweme, C1147150fqg c1147150fqg) {
        String stickerIDs;
        bizDataCompat.setShootWay(c1147150fqg.d);
        bizDataCompat.setDyLiteRedPacket(new DyliteRedPacket(c1147150fqg.c, null, c1147150fqg.a, c1147150fqg.b, null, null));
        if (bizDataCompat.getActivity() == null) {
            bizDataCompat.setActivity(new Activity(null, null, null, null));
        }
        Activity activity = bizDataCompat.getActivity();
        if (activity != null) {
            activity.setActivityExtraJson(c1147150fqg.e);
        }
        MainShootBizData mainShootBizData = bizDataCompat.getMainShootBizData();
        if (mainShootBizData != null) {
            if (aweme == null || (stickerIDs = aweme.getStickerIDs()) == null) {
                stickerIDs = "";
            }
            mainShootBizData.setSticker(stickerIDs);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_publish_toast_resp", 1).storeInt("toast_total_showed_times", 0);
    }

    public static boolean LJII(Aweme aweme, AbstractC21647719h2 abstractC21647719h2, C1147150fqg c1147150fqg) {
        String aid;
        boolean zAreEqual;
        if (!C1144030fle.LIZ.isCameraBottomEntrance()) {
            return false;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1147150fqg.getClass();
        if (!Intrinsics.areEqual(aid, (Object) null) || abstractC21647719h2 == null) {
            return false;
        }
        String str = abstractC21647719h2.j;
        if (Intrinsics.areEqual(str, "FAMILIAR")) {
            zAreEqual = Intrinsics.areEqual("homepage_familiar", (Object) null);
        } else {
            if (!Intrinsics.areEqual(str, "HOME")) {
                return false;
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null && iMFPageAbility.onFeedPage()) {
                zAreEqual = Intrinsics.areEqual("homepage_hot", (Object) null);
            } else {
                IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                if (iMFPageAbility2 == null || !iMFPageAbility2.z70()) {
                    return false;
                }
                zAreEqual = Intrinsics.areEqual("homepage_nearby", (Object) null);
            }
        }
        if (!zAreEqual) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Fragment fragment, IExternalService iExternalService, String str, String str2) {
        if (str != null) {
            DmtToast.makeNeutralToast(fragment.getActivity(), str).show();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartRecordFailed ");
        sb.append(str2);
        CrashlyticsWrapper.log("HomePageStartRecordHelper", StringBuilderCache.release(sb));
        iExternalService.monitorService().cancelRecordFirstFrame(str2);
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LJIIIZ(String str, String str2, Aweme aweme, Fragment fragment, C21626919dg mainPageViewModel, C1339020kq9 publishStickerViewModel, AbstractC21647719h2 mStateManager, C1BQH c1bqh, C1147150fqg shotExcitationDataViewModel) {
        String str3;
        Intrinsics.checkNotNullParameter(mainPageViewModel, "mainPageViewModel");
        Intrinsics.checkNotNullParameter(publishStickerViewModel, "publishStickerViewModel");
        Intrinsics.checkNotNullParameter(mStateManager, "mStateManager");
        Intrinsics.checkNotNullParameter(shotExcitationDataViewModel, "shotExcitationDataViewModel");
        if (str2 == null) {
            str3 = "main_page";
        } else {
            str3 = str2;
        }
        C1281390jLC c1281390jLC = new C1281390jLC(str3, "onPublishTabClick", "首页+号进入");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        CrashlyticsWrapper.log("HomePageStartRecordHelper", "HomePageStartRecordHelper onPublishTabClick");
        if (fragment != null && fragment.getActivity() != null && fragment.isAdded() && !fragment.isDetached()) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().isRecordNotLoginEnabled("direct_shoot")) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = companion.asyncSpi(null);
                asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
                FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                asyncServiceAsyncSpi.withDialog(fragmentActivityRequireActivity);
                asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
                asyncServiceAsyncSpi.execute(new ALambdaS0S2700000_28(str, str2, aweme, fragment, mainPageViewModel, publishStickerViewModel, mStateManager, c1bqh, shotExcitationDataViewModel, 0));
                CrashlyticsWrapper.log("HomePageStartRecordHelper", "onPublishTabClick recordNotLogin return");
                return;
            }
            if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
                String string = fragment.getString(R.string.__res_0x7f1181fe);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                FragmentActivity fragmentActivityRequireActivity2 = fragment.requireActivity();
                String eventType = mainPageViewModel.getEventType();
                if (eventType == null) {
                    eventType = "homepage_hot";
                }
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", string);
                AccountProxyService.showLogin(fragmentActivityRequireActivity2, eventType, "click_shoot", c0vss.LIZ);
                CrashlyticsWrapper.log("HomePageStartRecordHelper", "onPublishTabClick need login before record return");
                return;
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi2 = companion.asyncSpi(null);
            asyncServiceAsyncSpi2.loadingRoute("/plugin/tools/shoot");
            FragmentActivity fragmentActivityRequireActivity3 = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            asyncServiceAsyncSpi2.withDialog(fragmentActivityRequireActivity3);
            asyncServiceAsyncSpi2.setSnapshot(c1281390jLC);
            asyncServiceAsyncSpi2.execute(new ALambdaS0S2700000_28(str, str2, aweme, fragment, mainPageViewModel, publishStickerViewModel, mStateManager, c1bqh, shotExcitationDataViewModel, 1));
            return;
        }
        CrashlyticsWrapper.log("HomePageStartRecordHelper", "onPublishTabClick params not valide return");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029e  */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(java.lang.String r20, java.lang.String r21, com.ss.android.ugc.aweme.feed.model.Aweme r22, com.ss.android.ugc.aweme.services.IExternalService r23, androidx.fragment.app.Fragment r24, X.C21626919dg r25, X.C1339020kq9 r26, X.AbstractC21647719h2 r27, X.C1147150fqg r28) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper.LJIIL(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.services.IExternalService, androidx.fragment.app.Fragment, X.19dg, X.0kq9, X.19h2, X.0fqg):void");
    }
}
