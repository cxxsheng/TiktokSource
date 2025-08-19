package com.ss.android.ugc.aweme.feed.widget.skylight;

import X.C03HC;
import X.C1317300kH7;
import X.C1IJ9;
import X.C2183781ARx;
import X.InterfaceC1659530tB6;
import X.InterfaceC1861810yRM;
import Y.AObjectS177S0100000_40;
import Y.AObjectS187S0100000_52;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompSkylight;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public abstract class AbsSkylightComponent extends AbsFeedComponent implements InterfaceC1861810yRM {
    public C1IJ9 j;
    public String k;
    public DialogShowingManager l;

    /* renamed from: m, reason: collision with root package name */
    public AObjectS187S0100000_52 f10198m;
    public AObjectS187S0100000_52 n;
    public AObjectS187S0100000_52 o;
    public AObjectS177S0100000_40 p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10199t;

    public abstract String LJJZ();

    public abstract String LJL();

    @Override // X.InterfaceC1861810yRM
    public final boolean isShowing() {
        C1IJ9 c1ij9 = this.j;
        if (c1ij9 == null || !c1ij9.isShowing()) {
            return false;
        }
        this.k = "skylight is Showing";
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroyView() {
        C1IJ9 c1ij9;
        super.onDestroyView();
        AObjectS177S0100000_40 aObjectS177S0100000_40 = this.p;
        if (aObjectS177S0100000_40 != null && (c1ij9 = this.j) != null) {
            c1ij9.LJFF(aObjectS177S0100000_40);
        }
        C1IJ9 c1ij92 = this.j;
        if (c1ij92 != null) {
            c1ij92.LJ();
        }
        this.j = null;
        AObjectS187S0100000_52 aObjectS187S0100000_52 = this.f10198m;
        if (aObjectS187S0100000_52 != null) {
            C1317300kH7.LIZ.getClass();
            C1317300kH7.LIZIZ.removeObserver(aObjectS187S0100000_52);
        }
        AObjectS187S0100000_52 aObjectS187S0100000_522 = this.o;
        if (aObjectS187S0100000_522 != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(aObjectS187S0100000_522);
        }
        AObjectS187S0100000_52 aObjectS187S0100000_523 = this.n;
        if (aObjectS187S0100000_523 != null) {
            Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZJ.removeObserver(aObjectS187S0100000_523);
        }
        this.l = null;
        this.f10198m = null;
        this.o = null;
        this.n = null;
    }

    @Override // X.InterfaceC1861810yRM
    public final boolean canShow() {
        boolean zIsLongPressLayerShowing;
        Context context;
        Context context2;
        Integer numValueOf;
        if (!this.r && !this.s) {
            if (this.q) {
                this.k = "isAntiAddictionShowing = true";
            } else if (!isShowing()) {
                if (!this.a.feedViewPagerContext().LJIILIIL()) {
                    this.k = "isViewPagerIdle = false";
                    return false;
                }
                if (CleanModeService.INSTANCE.isCleanModeOn(getFragment(), getEventType())) {
                    this.k = "isInCleanMode = true";
                    return false;
                }
                Aweme currentAweme = getCurrentAweme();
                Integer numValueOf2 = null;
                if (currentAweme != null && (numValueOf = Integer.valueOf(currentAweme.getAwemeType())) != null && (numValueOf.intValue() == 12 || numValueOf.intValue() == 201 || numValueOf.intValue() == 147 || numValueOf.intValue() == 7000)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("current Aweme type = ");
                    Aweme currentAweme2 = getCurrentAweme();
                    if (currentAweme2 != null) {
                        numValueOf2 = Integer.valueOf(currentAweme2.getAwemeType());
                    }
                    sb.append(numValueOf2);
                    this.k = StringBuilderCache.release(sb);
                    return false;
                }
                if (!this.a.getDialogControllerP().LJII() && !this.a.getDialogControllerP().LJI()) {
                    if (this.l == null && (context2 = getContext()) != null) {
                        this.l = DialogShowingManager.Companion.getInstance(context2);
                    }
                    DialogShowingManager dialogShowingManager = this.l;
                    if (dialogShowingManager == null || !dialogShowingManager.isLongPressLayerShowing(true)) {
                        if (FeedPinchService.INSTANCE.getSpeedService().LIZ()) {
                            this.k = "isInLongPressFastSpeedMode = true";
                            return false;
                        }
                        return true;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dialogShowing: share:");
                sb2.append(this.a.getDialogControllerP().LJII());
                sb2.append(", comment:");
                sb2.append(this.a.getDialogControllerP().LJI());
                sb2.append(", longPress:");
                if (this.l == null && (context = getContext()) != null) {
                    this.l = DialogShowingManager.Companion.getInstance(context);
                }
                DialogShowingManager dialogShowingManager2 = this.l;
                if (dialogShowingManager2 != null) {
                    zIsLongPressLayerShowing = dialogShowingManager2.isLongPressLayerShowing(true);
                } else {
                    zIsLongPressLayerShowing = false;
                }
                sb2.append(zIsLongPressLayerShowing);
                this.k = StringBuilderCache.release(sb2);
                return false;
            }
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isTopViewShowing: ");
        sb3.append(this.r);
        sb3.append(", isNormalSplashShowing: ");
        sb3.append(this.s);
        this.k = StringBuilderCache.release(sb3);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSkylightComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = "";
        this.f10199t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 469));
    }

    public final void LJLIL(String from, String errorMessage) {
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        FamiliarCompSkylight familiarCompSkylight = (FamiliarCompSkylight) this;
        String str2 = familiarCompSkylight.v;
        String str3 = familiarCompSkylight.w;
        if (isShowing()) {
            str = "expanded";
        } else {
            str = "closed";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from = ");
        sb.append(from);
        sb.append(", ");
        sb.append(errorMessage);
        C2183781ARx.LIZIZ(1, str2, str3, str, "expanded", StringBuilderCache.release(sb));
    }
}
