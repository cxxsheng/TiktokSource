package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice;

import X.AbstractC20666215n7;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1076660e0z;
import X.C1919770zwq;
import X.C20665815n3;
import X.C20665915n4;
import X.C781670Ueg;
import X.InterfaceC1350730l92;
import X.InterfaceC1351100l9d;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialog;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.commerce.sdk.share.ExplosiveSubsidyChannelDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.ShareSeckillChannelDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.EcomActivityLynxDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.MallDrainageDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.MallDrainageLynxDialog;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.ShareShoppingLynxDialog;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ECShareBeforeReturnService implements InterfaceC1350730l92 {
    public static final Lazy<ECShareBeforeReturnService> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(82));
    public final String LIZ = "0";
    public final String LIZIZ = ProfileManager.VERSION;
    public final String LIZJ = "2";

    public static AbstractC20666215n7 LIZLLL(C20665915n4 c20665915n4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC20666215n7() { // from class: X.15n6
            public final int LIZ = 1001;

            @Override // X.AbstractC20666215n7
            public final boolean LIZJ(C20665915n4 c20665915n42) {
                int iIntValue;
                C20665815n3 c20665815n3LIZ;
                Integer numLIZ;
                if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (numLIZ = c20665815n3LIZ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = -1;
                }
                if (iIntValue == this.LIZ) {
                    return true;
                }
                return false;
            }

            public static void LIZLLL(C20665915n4 c20665915n42, Boolean bool) {
                C20665815n3 c20665815n3LIZ;
                C968280bCB c968280bCBLJFF;
                int iIntValue;
                IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
                if (iGrowthShoppingServiceLJIL != null) {
                    Bundle bundle = new Bundle();
                    if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (c968280bCBLJFF = c20665815n3LIZ.LJFF()) != null) {
                        Integer numLIZIZ = c968280bCBLJFF.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        bundle.putInt("apply_status", iIntValue);
                        bundle.putString("push_text", c968280bCBLJFF.LIZLLL());
                        bundle.putString("append_text", c968280bCBLJFF.LIZ());
                        bundle.putString("icon_url", c968280bCBLJFF.LIZJ());
                        bundle.putString("toast", c968280bCBLJFF.LJ());
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            bundle.putInt("delay_time", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                        }
                    }
                    iGrowthShoppingServiceLJIL.LIZLLL(bundle);
                }
            }

            @Override // X.AbstractC20666215n7
            public final AppCompatDialog LIZ(Schema schema, String type, String tag, String command, Context context, C20665915n4 c20665915n42, boolean z, String clipStr) {
                C20665815n3 c20665815n3LIZ;
                C20660615mD c20660615mDLJ;
                C20661315mK c20661315mKLJI;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(clipStr, "clipStr");
                String strLIZJ = null;
                if (!z) {
                    return null;
                }
                LIZLLL(c20665915n42, null);
                ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
                if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (c20660615mDLJ = c20665815n3LIZ.LJ()) != null && (c20661315mKLJI = c20660615mDLJ.LJI()) != null) {
                    strLIZJ = c20661315mKLJI.LIZJ();
                }
                return iCommandServiceLIZJ.LJIILLIIL(context, schema, type, tag, command, strLIZJ);
            }

            @Override // X.AbstractC20666215n7
            public final boolean LIZIZ(Context context, Function0<Unit> jumpToOriginTragetScene, Function0<Unit> function0, Map<String, ? extends Object> map, String promotionId, String str, String str2, String str3, JSONObject jSONObject, String originUrl, String newTargetSchema, C20665915n4 c20665915n42, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(jumpToOriginTragetScene, "jumpToOriginTragetScene");
                Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                Intrinsics.checkNotNullParameter(originUrl, "originUrl");
                Intrinsics.checkNotNullParameter(newTargetSchema, "newTargetSchema");
                if (z) {
                    LIZLLL(c20665915n42, Boolean.TRUE);
                }
                super.LIZIZ(context, jumpToOriginTragetScene, function0, map, promotionId, str, str2, str3, jSONObject, originUrl, newTargetSchema, c20665915n42, z);
                return false;
            }
        });
        arrayList.add(new AbstractC20666215n7() { // from class: X.15n5
            @Override // X.AbstractC20666215n7
            public final boolean LIZJ(C20665915n4 c20665915n42) {
                C20665815n3 c20665815n3LIZ;
                Integer numLIZ;
                if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (numLIZ = c20665815n3LIZ.LIZ()) != null) {
                    int iIntValue = numLIZ.intValue();
                    if (iIntValue == 2 || iIntValue == 3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.AbstractC20666215n7
            public final AppCompatDialog LIZ(Schema schema, String type, String tag, String command, Context context, C20665915n4 c20665915n42, boolean z, String clipStr) {
                C20665815n3 c20665815n3LIZ;
                C20660615mD c20660615mDLJ;
                C20665815n3 c20665815n3LIZ2;
                Integer numLIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(clipStr, "clipStr");
                if (!z || c20665915n42 == null || (c20665815n3LIZ = c20665915n42.LIZ()) == null || (c20660615mDLJ = c20665815n3LIZ.LJ()) == null || (c20665815n3LIZ2 = c20665915n42.LIZ()) == null || (numLIZ = c20665815n3LIZ2.LIZ()) == null) {
                    return null;
                }
                if (numLIZ.intValue() == 2) {
                    return new ShareSeckillChannelDialog(context, schema, type, tag, command, c20660615mDLJ, clipStr);
                }
                if (numLIZ.intValue() != 3) {
                    return null;
                }
                return new ExplosiveSubsidyChannelDialog(context, schema, type, tag, command, c20660615mDLJ, clipStr);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[PHI: r4
              0x003c: PHI (r4v1 java.lang.Integer) = (r4v0 java.lang.Integer), (r4v3 java.lang.Integer), (r4v3 java.lang.Integer), (r4v3 java.lang.Integer) binds: [B:35:0x0092, B:10:0x002e, B:12:0x0034, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
            @Override // X.AbstractC20666215n7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(android.content.Context r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, org.json.JSONObject r14, java.lang.String r15, java.lang.String r16, X.C20665915n4 r17, boolean r18) {
                /*
                    r5 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "jumpToOriginTragetScene"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "promotionId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "originUrl"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    java.lang.String r0 = "newTargetSchema"
                    r1 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    if (r18 == 0) goto L95
                    r2 = 0
                    if (r17 == 0) goto L91
                    X.15n3 r0 = r17.LIZ()
                    if (r0 == 0) goto L91
                    java.lang.Integer r4 = r0.LIZ()
                L2a:
                    X.15n3 r0 = r17.LIZ()
                    if (r0 == 0) goto L3c
                    X.15mD r0 = r0.LJ()
                    if (r0 == 0) goto L3c
                    java.lang.String r3 = r0.LJIIJ()
                    if (r3 != 0) goto L3e
                L3c:
                    java.lang.String r3 = ""
                L3e:
                    if (r4 == 0) goto L95
                    int r1 = r4.intValue()
                    r0 = 2
                    if (r1 == r0) goto L4e
                    int r1 = r4.intValue()
                    r0 = 3
                    if (r1 != r0) goto L95
                L4e:
                    android.content.Intent r1 = new android.content.Intent
                    com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
                    java.lang.Class r0 = r0.DeepLinkHandlerActivity_class()
                    r1.<init>(r6, r0)
                    android.net.Uri r0 = android.net.Uri.parse(r3)
                    r1.setData(r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r6, r1)
                    if (r17 == 0) goto L82
                    X.15n3 r0 = r17.LIZ()
                    if (r0 == 0) goto L82
                    X.15mD r0 = r0.LJ()
                    if (r0 == 0) goto L82
                    X.15mF r0 = r0.LIZJ()
                    if (r0 == 0) goto L82
                    java.lang.Integer r0 = r0.LIZJ()
                    if (r0 == 0) goto L82
                    r0.intValue()
                L82:
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
                    X.15nA r1 = r0.getShareService()
                    r0 = 20
                    r1.LJIL(r0, r15, r2)
                    r0 = 1
                    return r0
                L91:
                    r4 = r2
                    if (r17 == 0) goto L3c
                    goto L2a
                L95:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20666015n5.LIZIZ(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, X.15n4, boolean):boolean");
            }
        });
        arrayList.add(new AbstractC20666215n7() { // from class: X.15n8
            @Override // X.AbstractC20666215n7
            public final AppCompatDialog LIZ(Schema schema, String type, String tag, String command, Context context, C20665915n4 c20665915n42, boolean z, String clipStr) {
                String strLIZIZ;
                C20665815n3 c20665815n3LIZ;
                C20665815n3 c20665815n3LIZ2;
                Integer numLIZ;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(clipStr, "clipStr");
                if (z && c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && c20665815n3LIZ.LJ() != null && (c20665815n3LIZ2 = c20665915n42.LIZ()) != null && (numLIZ = c20665815n3LIZ2.LIZ()) != null && numLIZ.intValue() == 4) {
                    if (C1027220cjF.LIZIZ().getShareExperimentService().LIZIZ()) {
                        return new MallDrainageLynxDialog(context, schema, type, tag, command, ECUserService.INSTANCE.getCurrentUserId(), c20665915n42, clipStr);
                    }
                    return new MallDrainageDialog(context, schema, type, tag, command, c20665915n42, clipStr);
                }
                if (!C1027220cjF.LIZIZ().getShareExperimentService().LIZIZ()) {
                    return null;
                }
                if (c20665915n42 == null || (strLIZIZ = c20665915n42.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                return new ShareShoppingLynxDialog(context, schema, type, tag, command, strLIZIZ, ECUserService.INSTANCE.getCurrentUserId(), c20665915n42, clipStr);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[PHI: r1
              0x003f: PHI (r1v2 java.lang.Integer) = (r1v1 java.lang.Integer), (r1v8 java.lang.Integer), (r1v8 java.lang.Integer), (r1v8 java.lang.Integer) binds: [B:27:0x007d, B:10:0x0031, B:12:0x0037, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
            @Override // X.AbstractC20666215n7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(android.content.Context r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, java.util.Map<java.lang.String, ? extends java.lang.Object> r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, org.json.JSONObject r18, java.lang.String r19, java.lang.String r20, X.C20665915n4 r21, boolean r22) {
                /*
                    r9 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "JumpToOriginTragetScene"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "promotionId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "originUrl"
                    r4 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "newTargetSchema"
                    r1 = r20
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r8 = 0
                    if (r22 == 0) goto Lad
                    r5 = 0
                    if (r21 == 0) goto L7c
                    X.15n3 r0 = r21.LIZ()
                    if (r0 == 0) goto L7c
                    java.lang.Integer r1 = r0.LIZ()
                L2d:
                    X.15n3 r0 = r21.LIZ()
                    if (r0 == 0) goto L3f
                    X.15mD r0 = r0.LJ()
                    if (r0 == 0) goto L3f
                    java.lang.String r7 = r0.LJIIJ()
                    if (r7 != 0) goto L41
                L3f:
                    java.lang.String r7 = ""
                L41:
                    com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
                    java.lang.Class r6 = r0.DeepLinkHandlerActivity_class()
                    r3 = 20
                    r2 = 1
                    if (r1 == 0) goto L80
                    int r1 = r1.intValue()
                    r0 = 4
                    if (r1 != r0) goto L80
                    if (r21 == 0) goto L61
                    X.15n3 r0 = r21.LIZ()
                    if (r0 == 0) goto L61
                    java.util.Map r5 = r0.LIZLLL()
                L61:
                    android.content.Intent r1 = new android.content.Intent
                    r1.<init>(r10, r6)
                    android.net.Uri r0 = android.net.Uri.parse(r7)
                    r1.setData(r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r10, r1)
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
                    X.15nA r0 = r0.getShareService()
                    r0.LJIL(r3, r4, r5)
                    return r2
                L7c:
                    r1 = r5
                    if (r21 == 0) goto L3f
                    goto L2d
                L80:
                    boolean r0 = X.C1027390cjW.LIZ(r7)
                    if (r0 != r2) goto Lad
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
                    X.15nA r1 = r0.getShareService()
                    if (r21 == 0) goto L9a
                    X.15n3 r0 = r21.LIZ()
                    if (r0 == 0) goto L9a
                    java.util.Map r5 = r0.LIZLLL()
                L9a:
                    r1.LJIL(r3, r4, r5)
                    android.content.Intent r1 = new android.content.Intent
                    r1.<init>(r10, r6)
                    android.net.Uri r0 = android.net.Uri.parse(r7)
                    r1.setData(r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r10, r1)
                    return r2
                Lad:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20666315n8.LIZIZ(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, X.15n4, boolean):boolean");
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC20666215n7 abstractC20666215n7 = (AbstractC20666215n7) it.next();
            if (abstractC20666215n7.LIZJ(c20665915n4)) {
                return abstractC20666215n7;
            }
        }
        return null;
    }

    public static void LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1351100l9d eCShareMonitorService = C1027220cjF.LIZIZ().getECShareMonitorService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_object", type);
        linkedHashMap.put("share_content", "product_detail");
        linkedHashMap.put("stage", "check_promotion_id");
        eCShareMonitorService.LIZ(linkedHashMap);
    }

    public static void LJ(C20665915n4 c20665915n4, String type, String status) {
        String str;
        String string;
        Integer numLIZJ;
        C20665815n3 c20665815n3LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1351100l9d eCShareMonitorService = C1027220cjF.LIZIZ().getECShareMonitorService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_object", type);
        linkedHashMap.put("share_content", "product_detail");
        linkedHashMap.put("stage", "before_return");
        if (c20665915n4 != null && (c20665815n3LIZ = c20665915n4.LIZ()) != null && c20665815n3LIZ.LJ() != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("empty_before_return", str);
        if (c20665915n4 == null || (numLIZJ = c20665915n4.LIZJ()) == null || (string = numLIZJ.toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("status_code", string);
        linkedHashMap.put("status", status);
        eCShareMonitorService.LIZ(linkedHashMap);
    }

    @Override // X.InterfaceC1350730l92
    public final void LIZ(final Function3 dialogCallBack, final Context context, final Schema schema, final String type, final String tag, final String command) {
        String strOptString;
        String strOptString2;
        int iIntValue;
        JSONObject jSONObjectLJ;
        String strOptString3;
        JSONObject jSONObjectLJ2;
        JSONObject jSONObjectLJ3;
        String strOptString4;
        JSONObject jSONObjectLJ4;
        JSONObject jSONObjectLJ5;
        String strOptString5;
        JSONObject jSONObjectLJ6;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogCallBack, "dialogCallBack");
        C1027220cjF.LIZIZ().getECShareMonitorService().beginMetric("share_reflow_monitor", "before_return_api_duration");
        String schema2 = schema.getSchema();
        String str = "";
        if (schema2 == null) {
            schema2 = "";
        }
        Uri uri = Uri.parse(schema2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String queryParameter = uri.getQueryParameter("activity_info");
        Integer numValueOf = null;
        if (queryParameter != null && (jSONObjectLJ5 = C1027390cjW.LJ(queryParameter)) != null && (strOptString5 = jSONObjectLJ5.optString("ecom_share_track_params")) != null && (jSONObjectLJ6 = C1027390cjW.LJ(strOptString5)) != null) {
            numValueOf = Integer.valueOf(jSONObjectLJ6.optInt("request_page"));
        }
        String queryParameter2 = uri.getQueryParameter("activity_info");
        if (queryParameter2 == null || (jSONObjectLJ3 = C1027390cjW.LJ(queryParameter2)) == null || (strOptString4 = jSONObjectLJ3.optString("ecom_share_track_params")) == null || (jSONObjectLJ4 = C1027390cjW.LJ(strOptString4)) == null || (strOptString = jSONObjectLJ4.optString("share_item_id")) == null) {
            strOptString = "";
        }
        String queryParameter3 = uri.getQueryParameter("activity_info");
        if (queryParameter3 == null || (jSONObjectLJ = C1027390cjW.LJ(queryParameter3)) == null || (strOptString3 = jSONObjectLJ.optString("ecom_share_track_params")) == null || (jSONObjectLJ2 = C1027390cjW.LJ(strOptString3)) == null || (strOptString2 = jSONObjectLJ2.optString("secuid")) == null) {
            strOptString2 = "";
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C781670Ueg c781670Ueg = new C781670Ueg(strOptString, strOptString2, string, numValueOf);
        Integer num = c781670Ueg.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String str2 = c781670Ueg.LIZJ;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = c781670Ueg.LIZLLL;
        Bundle bundle = new Bundle();
        String schema3 = schema.getSchema();
        if (schema3 != null) {
            str = schema3;
        }
        C1076660e0z.LIZ(iIntValue, 4, "", str2, str3, bundle, str, new Function2<Boolean, C20665915n4, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeReturnService$getReflowDialogForCommandScene$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, C20665915n4 c20665915n4) {
                C20665815n3 c20665815n3LIZ;
                C1919770zwq c1919770zwqLIZIZ;
                String strLJFF;
                C20665815n3 c20665815n3LIZ2;
                C1919770zwq c1919770zwqLIZIZ2;
                boolean zBooleanValue = bool.booleanValue();
                C20665915n4 c20665915n42 = c20665915n4;
                C1027220cjF.LIZIZ().getECShareMonitorService().endMetric("share_reflow_monitor", "before_return_api_duration");
                if (!zBooleanValue) {
                    Function3<Boolean, AppCompatDialog, Boolean, Unit> function3 = dialogCallBack;
                    if (function3 != null) {
                        Boolean bool2 = Boolean.FALSE;
                        function3.invoke(bool2, null, bool2);
                    }
                } else {
                    boolean z = true;
                    if (c20665915n42 != null && (c20665815n3LIZ = c20665915n42.LIZ()) != null && (c1919770zwqLIZIZ = c20665815n3LIZ.LIZIZ()) != null && (strLJFF = c1919770zwqLIZIZ.LJFF()) != null && StringUtilKt.isNotNullOrEmpty(strLJFF)) {
                        C1027220cjF.LIZIZ().getECShareMonitorService().beginMetric("share_reflow_monitor", "dialog_duration");
                        EcomActivityLynxDialog ecomActivityLynxDialog = new EcomActivityLynxDialog(context, schema, type, tag, command, ECUserService.INSTANCE.getCurrentUserId(), c20665915n42);
                        Function3<Boolean, AppCompatDialog, Boolean, Unit> function32 = dialogCallBack;
                        if (function32 != null) {
                            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                            if (c20665915n42 == null || (c20665815n3LIZ2 = c20665915n42.LIZ()) == null || (c1919770zwqLIZIZ2 = c20665815n3LIZ2.LIZIZ()) == null || !c1919770zwqLIZIZ2.LJ()) {
                                z = false;
                            }
                            function32.invoke(boolValueOf, ecomActivityLynxDialog, Boolean.valueOf(z));
                        }
                    } else {
                        Function3<Boolean, AppCompatDialog, Boolean, Unit> function33 = dialogCallBack;
                        if (function33 != null) {
                            Boolean bool3 = Boolean.FALSE;
                            function33.invoke(bool3, null, bool3);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, new JSONObject(), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x018f  */
    @Override // X.InterfaceC1350730l92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.share.command.Schema r25, final java.lang.String r26, final java.lang.String r27, final java.lang.String r28, final android.content.Context r29, final java.lang.String r30, final kotlin.jvm.functions.Function5<? super java.lang.Boolean, ? super java.lang.Boolean, ? super androidx.appcompat.app.AppCompatDialog, ? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeReturnService.LIZIZ(com.ss.android.ugc.aweme.share.command.Schema, java.lang.String, java.lang.String, java.lang.String, android.content.Context, java.lang.String, kotlin.jvm.functions.Function5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    @Override // X.InterfaceC1350730l92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final android.content.Context r33, final com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService$gotoGoodDetailPage$startAnchorV3$1 r34, final kotlin.jvm.functions.Function0 r35, final java.util.Map r36, final java.lang.String r37, final java.lang.String r38, final java.lang.String r39, final java.lang.String r40, final org.json.JSONObject r41, final java.lang.String r42, final java.lang.String r43, java.lang.String r44) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.ECShareBeforeReturnService.LIZJ(android.content.Context, com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService$gotoGoodDetailPage$startAnchorV3$1, kotlin.jvm.functions.Function0, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
