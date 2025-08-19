package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC1566370qkq;
import X.C0VV8;
import X.C116G;
import X.C1491440onz;
import X.C1504570p9A;
import X.C1504600p9D;
import X.C1506490pCG;
import X.C1514590pPK;
import X.C1550820qLl;
import X.C1551290qMW;
import X.C1555450qTE;
import X.C1558280qXn;
import X.C1558370qXw;
import X.C1573560qwR;
import X.C21629519e6;
import X.C531500Km9;
import X.C805610VcC;
import X.C818910Vxe;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CommercializeGlueDependImpl implements ICommercializeGlueDepend {
    public static volatile CommercializeGlueDependImpl LIZ;

    public static CommercializeGlueDependImpl LJII() {
        if (LIZ == null) {
            synchronized (CommercializeGlueDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeGlueDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getType().intValue() == 13015) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final List<IBridgeMethod> LJFF(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(DefaultBridges.LJFF(providerFactory));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LIZLLL(Aweme aweme) {
        String strOptString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAnchorInfo() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            Intrinsics.checkNotNull(anchorInfo);
            if (!TextUtils.isEmpty(anchorInfo.getExtra())) {
                try {
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    Intrinsics.checkNotNull(anchorInfo2);
                    JSONObject jSONObjectOptJSONObject = new JSONObject(anchorInfo2.getExtra()).optJSONObject("ab");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("comment_show");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                        return true;
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.ba.anc55", "shosgenancincom1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue() && !C21629519e6.LJJIIZI(aweme)) {
            if (aweme.getAnchorInfo() != null && aweme.getAnchorInfo().getType().intValue() == 20002) {
                if (aweme.getPromotion() != null) {
                    return true;
                }
                return false;
            }
            if (aweme.getStatus().isWithGoods() && aweme.getPromotion() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final List<IBridgeMethod> LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.mutableListOf(new C1506490pCG(providerFactory), new C1504570p9A(providerFactory), new C1555450qTE(providerFactory), new C1551290qMW(providerFactory), new C116G(providerFactory), new C1558280qXn(providerFactory), AdCardServiceImpl.LIZ().createRequestPermissionMethod(providerFactory), AdCardServiceImpl.LIZ().createGetLiveRoomInfoMethod(providerFactory), new ShareMethod(providerFactory), new C531500Km9(providerFactory), new C805610VcC(providerFactory), new C0VV8(providerFactory), new C1504600p9D("preview_picture", new C1491440onz(), providerFactory), new C1573560qwR(providerFactory), new C1550820qLl(providerFactory), new C1514590pPK(providerFactory));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if (r2.equals("honor") == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r2.equals("huawei") == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(r12.getClassLoader(), "com.huawei.android.util.HwNotchSizeUtil").getMethod("hasNotchInScreen", new java.lang.Class[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(r12.getPackageManager(), r12.getPackageName(), 128);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "getApplicationInfo(...)");
        r1 = r0.metaData;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cf, code lost:
    
        if (r1 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        if (r1.get("android.notch_support") == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00db, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.com1.spl.spl21", "allnot3layhua", "android/content/pm/PackageManager$NameNotFoundException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e0, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.com1.spl.spl21", "allnot3layhua", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e9, code lost:
    
        return X.C840640Wrb.LIZ(r12);
     */
    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.app.Activity r12) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.depend.CommercializeGlueDependImpl.LIZIZ(android.app.Activity):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean startAdsAppActivity(Context context, String str) {
        return C1558370qXw.LIZ(context, str, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeGlueDepend
    public final boolean LIZJ(String str, Aweme aweme, int i) {
        return AbstractC1566370qkq.LJJIJ(str, aweme, i);
    }
}
