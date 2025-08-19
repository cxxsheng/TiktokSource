package com.ss.android.ugc.aweme.refactor.main.share.improve.action;

import X.C0M60;
import X.C1083510eC2;
import X.C1280360jJX;
import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class ReuseMvThemeAction implements SheetAction {
    public final Aweme a;
    public final String b;
    public final String c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f083373;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.reuseMvTheme.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f085939;
        }
        return R.drawable.__res_0x7f083372;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (AvOutsideServiceImpl.LIZ().abTestService().abCutsameNameText() == 1) {
            return R.string.__res_0x7f117695;
        }
        return R.string.__res_0x7f117694;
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:34:0x00ec, B:38:0x00fc, B:36:0x00f2), top: B:139:0x00ec }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b5  */
    /* JADX WARN: Type inference failed for: r0v122, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v139, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void execute(final android.content.Context r18, com.ss.android.ugc.aweme.sharer.ui.SharePackage r19) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.main.share.improve.action.ReuseMvThemeAction.execute(android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    public ReuseMvThemeAction(Aweme aweme, String eventType, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = aweme;
        this.b = eventType;
        this.c = str;
    }

    public final void LIZ(final Context context, final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.refactor.main.share.improve.action.ReuseMvThemeAction$launchAlbumUsePreset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                boolean z;
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
                Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
                String str4 = str2;
                Aweme aweme = this.a;
                if (aweme != null && AwemeUtilKt.LJIILIIL(aweme)) {
                    z = true;
                } else {
                    z = false;
                }
                String str5 = str;
                PixelPlasticEnterFrom.PageAnchor pageAnchor = PixelPlasticEnterFrom.PageAnchor.INSTANCE;
                PixelPlasticContextModel pixelPlasticContextModel = new PixelPlasticContextModel("mv_page", str5, pageAnchor.getName(), pageAnchor, this.b, null, new PixelPlasticPerformanceMob(jCurrentTimeMillis, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra(str3, null, null), null, null, null, null, null, 0, null);
                HashMap map = new HashMap();
                String str6 = str3;
                map.put("extra_fetch_vid_features", Boolean.TRUE);
                if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
                    map.put("extra_item_id", str6);
                }
                IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activityLIZIZ, str4, z, pixelPlasticContextModel, null, false, 0, null, map, ReportExperiment.MASK_REPORT, null);
                return Unit.INSTANCE;
            }
        });
    }
}
