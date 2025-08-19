package com.ss.android.ugc.aweme.inspire.detail.feed;

import X.AbstractC21411818k5;
import X.C03LR;
import X.C1440650nU4;
import X.C2268221DjV;
import X.C424330Gdg;
import X.C424420Gdp;
import Y.AObserverS241S0100000_9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.InspireTabDetailPageUIOpt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.view.FeedDetailInspireLoraUgcDescriptionLayout;
import com.ss.android.ugc.tools.view.style.StyleAlwaysMarqueeTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes12.dex */
public final class RecordInspireDetailInfoModule extends QUIModule {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecordInspireDetailInfoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AnonymousClass1();
    }

    public final int LJIIZILJ() {
        return ((Number) this.a.getValue()).intValue();
    }

    public RecordInspireDetailInfoModule() {
        super(-1, null);
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(628));
    }

    /* renamed from: com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailInfoModule$presenter$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends AbstractC21411818k5 {
        public StyleAlwaysMarqueeTextView c;
        public DuxTextView d;
        public DuxTextView e;
        public SmartAvatarBorderView f;
        public DuxTextView g;
        public DuxTextView h;
        public View i;
        public View j;
        public Aweme k;
        public NewFaceStickerBean l;

        /* renamed from: m, reason: collision with root package name */
        public FeedDetailInspireLoraUgcDescriptionLayout f10925m;
        public ICategory n;
        public String o;

        public static RecordConfig Y() {
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.enterFrom("card_detail_page");
            String str = C424420Gdp.LIZ.LIZ;
            if (str == null) {
                str = "record_inspire_detail";
            }
            builder.shootWay(str);
            String str2 = C424420Gdp.LIZ.LIZJ;
            if (str2 == null) {
                str2 = "record_inspire_detail";
            }
            builder.shootEnterFrom(str2);
            builder.shootPreviousPage("record_inspire_detail");
            return builder.build();
        }

        @Override // X.AbstractC21411818k5
        public final void T() {
            GenericDraweeHierarchy hierarchy;
            this.c = (StyleAlwaysMarqueeTextView) getQuery().find(R.id.lz_).viewNullable();
            this.d = (DuxTextView) getQuery().find(R.id.lz7).viewNullable();
            this.e = (DuxTextView) getQuery().find(R.id.lz8).viewNullable();
            SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) getQuery().find(R.id.lz4).viewNullable();
            this.f = smartAvatarBorderView;
            if (smartAvatarBorderView != null) {
                smartAvatarBorderView.setBorderWidthPx(0);
            }
            SmartAvatarBorderView smartAvatarBorderView2 = this.f;
            if (smartAvatarBorderView2 != null && (hierarchy = smartAvatarBorderView2.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f080ce7);
            }
            this.g = (DuxTextView) getQuery().find(R.id.lz5).viewNullable();
            this.h = (DuxTextView) getQuery().find(R.id.lz6).viewNullable();
            this.i = getQuery().find(R.id.lz9).viewNullable();
            this.j = getQuery().find(R.id.lz__res_0x7f0a50f3).viewNullable();
            this.f10925m = (FeedDetailInspireLoraUgcDescriptionLayout) getQuery().find(R.id.l0a).viewNullable();
        }

        public AnonymousClass1() {
        }

        public static boolean Z(TmpMaterialDetail tmpMaterialDetail) {
            String lokiId;
            if (tmpMaterialDetail.getType() != InspirationMaterialType.VideoTemplatePixel.getType()) {
                if (tmpMaterialDetail.getType() == InspirationMaterialType.VideoTemplateVimo.getType() || tmpMaterialDetail.getType() == InspirationMaterialType.UlikeVimoTemplate.getType()) {
                    TemplateResponseItem template = tmpMaterialDetail.getTemplate();
                    String lokiId2 = null;
                    if (template != null && (lokiId = template.getLokiId()) != null && !StringsKt__StringsKt.isBlank(lokiId)) {
                        TemplateResponseItem template2 = tmpMaterialDetail.getTemplate();
                        if (template2 != null) {
                            lokiId2 = template2.getLokiId();
                        }
                        if (Intrinsics.areEqual("0", lokiId2)) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            if (!C424330Gdg.LJII(tmpMaterialDetail.getTemplate())) {
                return true;
            }
            return false;
        }

        public final void W(String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://user/profile");
            if (Intrinsics.areEqual(uid, C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                c1440650nU4.LIZIZ("profile_landing_tab", 4);
            } else {
                c1440650nU4.LIZLLL("landing_tab", "effect_tab");
            }
            c1440650nU4.LIZLLL("uid", uid);
            String strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
            SmartRouter.buildRoute(getQContext().context(), strLJ).open();
        }

        public final String X(long j) {
            String displayCount2 = NumberFormatWithSpace.getDisplayCount2(j);
            Intrinsics.checkNotNull(displayCount2);
            if (Character.isDigit(StringsKt___StringsKt.last(displayCount2))) {
                String string = getQContext().context().getString(R.string.__res_0x7f11740c, NumberFormatWithSpace.getDisplayCount2(j));
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = getQContext().context().getString(R.string.__res_0x7f11740c, NumberFormatWithSpace.getDisplayCount2(j));
            Intrinsics.checkNotNull(string2);
            return string2;
        }

        @Override // X.AbstractC21411818k5
        public final void observeVM(Fragment fragment) {
            FeedItemFragmentVM feedItemFragmentVM;
            if (fragment != null && fragment.getFragmentManager() != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null) {
                feedItemFragmentVM.Q5.observe(fragment, new C03LR(new ALambdaS893S0100000_9(this, 214)));
                feedItemFragmentVM.N5.observe(fragment, new AObserverS241S0100000_9(this, 0));
                feedItemFragmentVM.getDoAdaptation().observe(fragment, new AObserverS241S0100000_9(this, 1));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:116:0x0216  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0231  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x0240  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x024f  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x043c  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x0506  */
        /* JADX WARN: Removed duplicated region for block: B:304:0x0522  */
        /* JADX WARN: Removed duplicated region for block: B:319:0x0550  */
        /* JADX WARN: Removed duplicated region for block: B:357:0x05e4  */
        /* JADX WARN: Removed duplicated region for block: B:367:0x0612  */
        /* JADX WARN: Removed duplicated region for block: B:370:0x0621  */
        /* JADX WARN: Removed duplicated region for block: B:371:0x0623 A[PHI: r7
          0x0623: PHI (r7v6 java.util.List<java.lang.String>) = (r7v36 java.util.List<java.lang.String>), (r7v37 java.util.List<java.lang.String>) binds: [B:346:0x05c0, B:348:0x05c6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:374:0x0631  */
        /* JADX WARN: Removed duplicated region for block: B:376:0x0635  */
        /* JADX WARN: Removed duplicated region for block: B:379:0x0644  */
        /* JADX WARN: Removed duplicated region for block: B:388:0x065e  */
        /* JADX WARN: Removed duplicated region for block: B:390:0x0662  */
        /* JADX WARN: Removed duplicated region for block: B:397:0x0675  */
        /* JADX WARN: Removed duplicated region for block: B:400:0x0684  */
        /* JADX WARN: Removed duplicated region for block: B:401:0x068f  */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
        @Override // X.AbstractC21411818k5
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void U(com.ss.android.ugc.aweme.feed.model.VideoItemParams r23) {
            /*
                Method dump skipped, instructions count: 1736
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailInfoModule.AnonymousClass1.U(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void V(com.ss.android.ugc.aweme.feed.model.Aweme r9, com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r10) {
            /*
                Method dump skipped, instructions count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailInfoModule.AnonymousClass1.V(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean):void");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (InspireTabDetailPageUIOpt.INSTANCE.getValue()) {
            i = R.layout.__res_0x7f0d1163;
        } else {
            i = R.layout.__res_0x7f0d1162;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
