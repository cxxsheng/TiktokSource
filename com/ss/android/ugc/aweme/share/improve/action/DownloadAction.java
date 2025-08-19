package com.ss.android.ugc.aweme.share.improve.action;

import X.C0M60;
import X.C1081320e8V;
import X.C1086980eHd;
import X.C1093370eRw;
import X.C1093850eSi;
import X.C1694890u68;
import X.C19427310sm;
import X.C19914512pA;
import X.C20685515qE;
import X.C20696915s4;
import X.C20705415tR;
import X.C20722815wF;
import X.C20723115wI;
import X.C20723215wJ;
import X.C20724315wU;
import X.C20728115x6;
import X.C20728915xE;
import X.C21629519e6;
import X.InterfaceC1082590eAY;
import X.InterfaceC1312240k8x;
import X.InterfaceC20710615uH;
import X.InterfaceC20723815wP;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.DownloadMessageMonitorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.AwemeACLStruct;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DownloadAction implements SheetAction, InterfaceC1312240k8x {
    public static final String p = ChannelKey.download.getValue();
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final int g;
    public final InterfaceC20710615uH h;
    public final boolean i;
    public C20724315wU j;
    public C20728915xE k;
    public final InterfaceC20710615uH l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC20723815wP f12333m;
    public boolean n;
    public final String o;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        return R.drawable.__res_0x7f0859c8;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0859c8;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return p;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (LJIIZILJ()) {
            return R.string.__res_0x7f116714;
        }
        return R.string.__res_0x7f117776;
    }

    public final boolean LJIIZILJ() {
        List<ImageUrlStruct> list;
        if (this.b.getAwemeType() != 68 || (list = this.b.images) == null || list.size() != 1 || Intrinsics.areEqual(this.f, "pinch_view")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        Aweme aweme;
        if (this.b.getDownloadStatus() != 0 || this.b.isPaidSeries() || C1694890u68.LIZIZ(this.b) || this.b.isLimitedFreeSeries() || !this.d || (aweme = this.b) == null || aweme.getAwemeControl() == null || !aweme.getAwemeControl().canShare()) {
            return false;
        }
        if (aweme.getVideoControl() != null && aweme.getVideoControl().preventDownloadType != 5) {
            if (aweme.getVideoControl().preventDownloadType != 0) {
                return false;
            }
        } else if (aweme.isPreventDownload() || aweme.getDownloadStatus() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // X.InterfaceC1312240k8x
    public final void LIZ(C20728115x6 dialogListener) {
        Intrinsics.checkNotNullParameter(dialogListener, "dialogListener");
        new DownloadMutiPicHelper().LJFF(this.a, this.b, this.c, this.f, dialogListener);
    }

    public final void LJIILLIIL(boolean z) throws Resources.NotFoundException {
        if (LJIILJJIL(this.b, z)) {
            AwemeACLStruct.ACLCommonStruct aCLCommonStructLIZ = AwemeACLStruct.LIZ();
            String string = this.a.getResources().getString(R.string.__res_0x7f11b6e2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aCLCommonStructLIZ.setToastMsg(string);
            C1086980eHd.LIZIZ(this.b, this.c);
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            if (validTopActivity != null) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String string2 = this.a.getString(R.string.__res_0x7f11b6e2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxToastV2.LJFF(validTopActivity, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            }
            DownloadMessageMonitorUtils.LIZ(DownloadMessageMonitorUtils.ForbidType.PRIVATE, this.b);
            return;
        }
        new DownloadMutiPicHelper().LJ(this.a, this.b, this.c, this.f);
    }

    @Override // X.InterfaceC1312240k8x
    public final void LJ(Context context, SharePackage sharePackage) {
        if (context != null) {
            execute(context, sharePackage);
        }
    }

    @Override // X.InterfaceC1312240k8x
    public final void LIZJ(int i, Aweme aweme) {
        C20728915xE c20728915xE = this.k;
        if (c20728915xE != null) {
            c20728915xE.LJJLIIIJILLIZJL = i;
            c20728915xE.LJIJJ(aweme);
        }
    }

    public static boolean LJIILJJIL(Aweme aweme, boolean z) {
        if (z || C21629519e6.LJJJJLL(aweme) || aweme.getStatus() == null || !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1312240k8x
    public final void LJIIIIZZ(List imageNums, C20728115x6 dialogListener) {
        Intrinsics.checkNotNullParameter(imageNums, "imageNums");
        Intrinsics.checkNotNullParameter(dialogListener, "dialogListener");
        DownloadMutiPicHelper.LIZIZ(new DownloadMutiPicHelper(), this.a, this.b, this.c, imageNums, this.f, true, dialogListener, 128);
    }

    public final void LJIJ(SharePackage sharePackage, String str) {
        String str2;
        InterfaceC20723815wP interfaceC20723815wP = this.f12333m;
        if (interfaceC20723815wP != null) {
            interfaceC20723815wP.hideSheet();
        }
        DownloadMutiPicHelper downloadMutiPicHelper = new DownloadMutiPicHelper();
        downloadMutiPicHelper.LJIIJJI("is_from_graphic_detail", String.valueOf(sharePackage.getExtras().getInt("is_from_graphic_detail", 0)));
        downloadMutiPicHelper.LJIIJJI("pic_location", String.valueOf(sharePackage.getExtras().getInt("pic_location", this.b.photosCurPos) + 1));
        if (!Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f11773b)) && !Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f11773d))) {
            if (!Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f11136d)) && !Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f111370))) {
                if (Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f117753))) {
                    str2 = "save_as_video";
                    downloadMutiPicHelper.LJIIJJI("download_select_type", "save_as_video");
                    downloadMutiPicHelper.LJFF(this.a, this.b, this.c, this.f, downloadMutiPicHelper.LJI);
                    C1093850eSi.LIZ(this.g, "download_share", this.c, "save_image_to_video");
                } else if (Intrinsics.areEqual(str, this.a.getResources().getString(R.string.__res_0x7f117736))) {
                    str2 = "save_as_livephoto";
                    downloadMutiPicHelper.LJIIJJI("download_select_type", "save_as_livephoto");
                    Activity activity = this.a;
                    Aweme aweme = this.b;
                    String str3 = this.c;
                    Integer[] numArr = new Integer[1];
                    int i = aweme.photosCurPos;
                    if (i < 0) {
                        i = 0;
                    }
                    numArr[0] = Integer.valueOf(i);
                    DownloadMutiPicHelper.LIZIZ(downloadMutiPicHelper, activity, aweme, str3, CollectionsKt__CollectionsKt.arrayListOf(numArr), this.f, false, null, 448);
                    C1093850eSi.LIZ(this.g, "download_share", this.c, "save_as_live");
                } else {
                    str2 = "";
                }
            } else {
                str2 = "select_photo";
                downloadMutiPicHelper.LJIIJJI("download_select_type", "select_photo");
                Aweme aweme2 = this.b;
                Activity activity2 = this.a;
                String str4 = this.c;
                String str5 = this.f;
                Integer[] numArr2 = new Integer[1];
                int i2 = aweme2.photosCurPos;
                if (i2 < 0) {
                    i2 = 0;
                }
                numArr2[0] = Integer.valueOf(i2);
                downloadMutiPicHelper.LJI(aweme2, activity2, str4, str5, CollectionsKt__CollectionsKt.arrayListOf(numArr2));
                C1093850eSi.LIZ(this.g, "download_share", this.c, "save_selected_image");
            }
        } else {
            str2 = "current_photo";
            downloadMutiPicHelper.LJIIJJI("download_select_type", "current_photo");
            Activity activity3 = this.a;
            Aweme aweme3 = this.b;
            String str6 = this.c;
            Integer[] numArr3 = new Integer[1];
            int i3 = aweme3.photosCurPos;
            if (i3 < 0) {
                i3 = 0;
            }
            numArr3[0] = Integer.valueOf(i3);
            DownloadMutiPicHelper.LIZIZ(downloadMutiPicHelper, activity3, aweme3, str6, CollectionsKt__CollectionsKt.arrayListOf(numArr3), this.f, false, null, 448);
            C1093850eSi.LIZ(this.g, "download_share", this.c, "save_current_image");
        }
        C20685515qE.LIZ(this.b.getAwemeType(), this.c, str2);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ShareDependService.LIZ.getClass();
        Aweme awemeLJJLI = C1081320e8V.LIZ().LJJLI(this.b);
        C20723115wI c20723115wILJ = C20722815wF.LIZIZ.LJ(awemeLJJLI);
        if (OutsideShareRecomIMExperiment.LIZJ()) {
            IMProxy.get().getShareService().LJIIZILJ(this.b.getAid());
        }
        HashMap map = new HashMap();
        map.put("schema_type", Integer.valueOf(this.g));
        map.put("enter_from", this.c);
        map.put("object_id", sharePackage.getIdentifier());
        map.put("click_area", p);
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
        Object obj = sharePackage.getExtras().get("panel_name");
        if (obj == null) {
            obj = "";
        }
        map.put("panel_name", obj);
        C19914512pA.LIZ(map);
        C1093370eRw.LIZIZ(map);
        int i = C19427310sm.LIZ[c20723115wILJ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadAction hidden but invoke ");
                    sb.append(this.b.getAid());
                    CrashlyticsWrapper.log(6, "DownloadAction", StringBuilderCache.release(sb));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Activity context2 = this.a;
            Map<Integer, TokenCert> map2 = C20696915s4.LIZ;
            TokenCert cert = C20696915s4.LIZIZ(this.b);
            ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(this, sharePackage, 48);
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(cert, "cert");
            UGFileUtilsKt.doWithStoragePermission(context2, cert, new C20705415tR(aLambdaS567S0200000_42));
            return;
        }
        C20723215wJ c20723215wJ = c20723115wILJ.LIZIZ;
        if (c20723215wJ == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(c20723215wJ.LIZIZ);
        if (numValueOf != null) {
            numValueOf.intValue();
            String string = numValueOf.toString();
            if (string.length() > 1 && string.charAt(1) == '9') {
                DownloadActionKt.LIZ(awemeLJJLI, sharePackage);
                return;
            }
        }
        if (c20723215wJ == null || (str = c20723215wJ.LIZ) == null) {
            return;
        }
        AwemeACLStruct.LIZ().setToastMsg(str);
        C1086980eHd.LIZIZ(awemeLJJLI, this.c);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        DuxToastV2.INSTANCE.LJFF(validTopActivity, new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r20, final android.app.Activity r21, final com.ss.android.ugc.aweme.sharer.ui.SharePackage r22, boolean r23) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.action.DownloadAction.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, com.ss.android.ugc.aweme.sharer.ui.SharePackage, boolean):boolean");
    }

    public DownloadAction(Activity activity, Aweme aweme, String enterFrom, boolean z, boolean z2, String downloadMethod, int i, InterfaceC1082590eAY sceneType, InterfaceC20710615uH interfaceC20710615uH, boolean z3, int i2) {
        enterFrom = (i2 & 4) != 0 ? "" : enterFrom;
        z = (i2 & 8) != 0 ? true : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        downloadMethod = (i2 & 32) != 0 ? "click_download_icon" : downloadMethod;
        i = (i2 & 64) != 0 ? 0 : i;
        sceneType = (i2 & 128) != 0 ? SceneType.initial : sceneType;
        interfaceC20710615uH = (i2 & 256) != 0 ? null : interfaceC20710615uH;
        z3 = (i2 & 512) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.a = activity;
        this.b = aweme;
        this.c = enterFrom;
        this.d = z;
        this.e = z2;
        this.f = downloadMethod;
        this.g = i;
        this.h = interfaceC20710615uH;
        this.i = z3;
        this.l = interfaceC20710615uH;
        this.n = true;
        this.o = "click_download_icon";
    }
}
