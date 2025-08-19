package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC1332530kfg;
import X.AbstractC1566370qkq;
import X.AnonymousClass1980;
import X.C1030420coP;
import X.C14HE;
import X.C1554350qRS;
import X.C1554520qRj;
import X.C1555320qT1;
import X.C1564560qhv;
import X.C1566350qko;
import X.C1566690qlM;
import X.C1569200qpP;
import X.C2072207xN;
import X.C21400218iD;
import X.C21615119bm;
import X.C819590Vyk;
import X.C920003bv;
import X.C928960aAl;
import X.InterfaceC1555710qTe;
import X.InterfaceC1564960qiZ;
import X.InterfaceC714370RtQ;
import X.InterfaceC879330YUu;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.FeedAdHybridDataPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.NationalTask;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CommercializeFeedDependImpl implements ICommercializeFeedDepend {
    public static volatile CommercializeFeedDependImpl LIZ;

    public static CommercializeFeedDependImpl LJI() {
        if (LIZ == null) {
            synchronized (CommercializeFeedDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeFeedDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIJJLI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final InterfaceC879330YUu LIZJ() {
        return new C2072207xN();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final int getDesiredTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIIZILJ() {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Gson getGson() {
        return GsonProvider.CC.get().getGson();
    }

    public static ICommercializeFeedDepend LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeFeedDepend.class, false);
        if (serviceFromMap != null) {
            return (ICommercializeFeedDepend) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJ(String str) {
        return AbstractC1566370qkq.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIJJ(boolean z) {
        NotificationManager.LIZ().LJIJI(z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean isAwesomeSplashAd(Aweme aweme) {
        return CommonAdDataBaseUtils.LJJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIIZ(Aweme aweme) {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
            if (aweme != null) {
            }
            AbstractC1566370qkq.LIZ(awemeRawAdLIZIZ2, openUrl);
        }
        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        AbstractC1566370qkq.LIZ(awemeRawAdLIZIZ2, openUrl);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIL(Aweme aweme) {
        String openUrl;
        String openSchema;
        NationalTask nationalTask;
        NationalTask nationalTask2;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            String openSchema2 = null;
            if (awemeRawAdLIZIZ != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null && openUrl.length() != 0) {
                Uri uri = Uri.parse(openUrl);
                if (C928960aAl.LIZ(uri.toString())) {
                    LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null && (nationalTask2 = awemeRawAdLIZIZ2.getNationalTask()) != null) {
                        openSchema2 = nationalTask2.getOpenSchema();
                    }
                    if (loaderUtil.isNotNullOrEmpty(openSchema2)) {
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ3 == null || (nationalTask = awemeRawAdLIZIZ3.getNationalTask()) == null || (openSchema = nationalTask.getOpenSchema()) == null) {
                            openSchema = "";
                        }
                        Uri uriBuild = builderBuildUpon.appendQueryParameter("live_ad_national_task_schema", openSchema).build();
                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ4 != null) {
                            awemeRawAdLIZIZ4.setOpenUrl(uriBuild.toString());
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LIZ(Context context, Throwable th) {
        C819590Vyk.LJFF(context, th, R.string.__res_0x7f11316d);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Bundle LJIILL(Context context, Aweme aweme) {
        return LJIJI(context, aweme, false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LIZIZ(Context context, Aweme aweme) {
        return C21400218iD.LIZLLL().LJFF(context, aweme, 0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIIIZZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme != null) {
            AbstractC1566370qkq.LJJIII(aweme, eventType);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final InterfaceC1555710qTe LJIILLIIL(final Activity activity, final InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AbstractC1332530kfg(activity) { // from class: X.0kff
            @Override // X.InterfaceC714370RtQ
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                String string;
                Boolean boolValueOf = Boolean.valueOf(listener.onKeyDown(i, keyEvent));
                Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
                boolean zBooleanValue = boolValueOf.booleanValue();
                if (zBooleanValue) {
                    C0XNK c0xnk = C0XNK.LJII;
                    String[] strArr = new String[2];
                    strArr[0] = String.valueOf(i);
                    if (keyEvent != null) {
                        string = keyEvent.toString();
                    } else {
                        string = null;
                    }
                    strArr[1] = string;
                    c0xnk.LJIILIIL("onKeyDown", false, strArr);
                }
                return zBooleanValue;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIJ(Aweme aweme, String str) {
        EventBusWrapper.post(new DeleteAwemeEvent(aweme, str, "CommercializeFeedDependImpl.deleteAweme"));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIIJ(int i, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1030420coP.LIZJ().LIZ(i, new Runnable(callback) { // from class: X.0qlL
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(callback, "function");
                this.a = callback;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIILIIL(Aweme aweme, String str, Map map) {
        AnonymousClass1980.LJJLIIIJL(aweme, "draw_ad", "topview_splash_click", str, map, null, 32);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final Bundle LJIJI(Context context, Aweme aweme, boolean z) {
        Bundle bundleLIZIZ;
        if (aweme != null && !aweme.isAd()) {
            return null;
        }
        if (!z && (bundleLIZIZ = FeedAdHybridDataPreloadServiceImpl.LJIILIIL().LIZIZ(aweme)) != null) {
            return bundleLIZIZ;
        }
        Bundle bundle = new Bundle();
        C1564560qhv.LIZ(context, bundle, aweme);
        C1564560qhv.LIZIZ(context, bundle, aweme);
        C1564560qhv.LIZJ(context, bundle, aweme);
        if (context != null) {
            bundle.putInt("bundle_app_ad_from", 1);
            bundle.putBoolean("bundle_is_ad_fake", true);
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final void LJIILJJIL(Context context, Aweme aweme, C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        C21400218iD.LIZJ();
        C1554520qRj c1554520qRjLIZ = C1554350qRS.LIZ.LIZ(aweme, buttonClickEvent.LIZ.LJFF(), "draw_ad");
        c1554520qRjLIZ.LIZJ.LIZJ = buttonClickEvent.LIZ.LIZJ();
        c1554520qRjLIZ.LIZJ.LJ = true;
        c1554520qRjLIZ.LJI.LIZIZ = !Intrinsics.areEqual(buttonClickEvent.LIZ.LIZIZ(), "action");
        C1555320qT1.LIZ(c1554520qRjLIZ, context).execute();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LIZLLL(Context context, Aweme aweme, C21615119bm adViewController, int i, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        return LJIIJJI(context, aweme, adViewController, i, null, adOpenCallBack, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.ICommercializeFeedDepend
    public final boolean LJIIJJI(Context context, Aweme aweme, C21615119bm adViewController, int i, String str, InterfaceC1564960qiZ adOpenCallBack, C1566350qko c1566350qko) {
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        return C1569200qpP.LJJIJL(context, aweme, adViewController, i, str, adOpenCallBack, c1566350qko);
    }
}
