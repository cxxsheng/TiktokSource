package com.ss.android.ugc.aweme.modules.topBar.more;

import X.AnonymousClass0923;
import X.C092D;
import X.C0M4N;
import X.C2208151BNq;
import X.C549390LZu;
import X.C841600Wt9;
import X.InterfaceC2208141BNp;
import X.InterfaceC841560Wt5;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.modules.hotspot.RelatedVideoHotspotViewModel;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RelatedDislikeModule extends LongPressPanelAbsModule {
    public InterfaceC2208141BNp g;
    public InterfaceC2208141BNp h;
    public RelatedVideoViewModel i;
    public C0M4N j;
    public LongVideoViewModel k;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RelatedDislikeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return RelatedPriority.DISLIKE;
    }

    public final void LJJJIL() {
        FragmentActivity activity = LJIJ().LIZIZ();
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((C2208151BNq) ViewModelProviders.of(activity).get(C2208151BNq.class)).a.getClass();
        CharSequence text = LJIJ().LIZIZ().getText(R.string.__res_0x7f117557);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        DuxToast.showText(LJIJ().LIZIZ(), text);
    }

    public final void LJJIZ(Function0<Unit> function0) {
        InterfaceC2208141BNp interfaceC2208141BNp = this.h;
        if (interfaceC2208141BNp == null) {
            return;
        }
        if (!interfaceC2208141BNp.hasNext()) {
            LJJJIL();
        } else {
            interfaceC2208141BNp.next().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, (RelatedDislikeModule) function0, (Function0<Unit>) 146), 104), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(451), 104));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = (InterfaceC2208141BNp) ViewModelProviders.of(LJIJ().LIZIZ()).get(C549390LZu.class);
        this.h = (InterfaceC2208141BNp) ViewModelProviders.of(LJIJ().LIZIZ()).get(RelatedVideoHotspotViewModel.class);
        this.j = (C0M4N) ViewModelProviders.of(LJIJ().LIZIZ()).get(RelatedVideoHotspotViewModel.class);
        this.i = C092D.LIZIZ(LJIJ().LIZIZ());
        this.k = AnonymousClass0923.LIZ(LJIJ().LIZIZ());
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String string = context.getResources().getString(R.string.__res_0x7f117525);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f117525));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082d07, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS930S0100000_46(this, 662));
        return longPressPanelCommonItemViewLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7) {
        /*
            r5 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xigua.XiGuaDiversionFilterExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            r1 = 0
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r5.LJIJ()
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ()
            if (r0 == 0) goto L75
            androidx.fragment.app.FragmentActivity r0 = X.C300640Bjf.LIZ(r0)
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.vm.RelatedVideoViewModel r0 = X.C092D.LIZIZ(r0)
            r0.getClass()
            java.lang.String r0 = "video_title"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L75
            r1 = 1
            if (r6 == 0) goto L75
            boolean r0 = r6.isAwemeFromXiGua()
            if (r0 != r1) goto L40
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment.LIZIZ()
            if (r0 != 0) goto L5a
            if (r6 == 0) goto L75
        L40:
            com.ss.ugc.aweme.RelatedVideoExtraStruct r0 = r6.relatedVideoExtra
            if (r0 == 0) goto L5d
            int r0 = r0.relatedItemDiversionType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L5b
            int r0 = r0.intValue()
            if (r0 != r1) goto L5b
            if (r6 == 0) goto L75
            boolean r0 = r6.isAwemeFromXiGua()
            if (r0 != r1) goto L5d
        L5a:
            return
        L5b:
            if (r6 == 0) goto L75
        L5d:
            com.ss.ugc.aweme.RelatedVideoExtraStruct r0 = r6.relatedVideoExtra
            if (r0 == 0) goto L75
            int r0 = r0.relatedItemDiversionType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L75
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L75
            boolean r0 = X.C202518145x.LIZ
            if (r0 != 0) goto L75
            return
        L75:
            boolean r0 = r6.isCopyRightLongVideo()
            if (r0 == 0) goto La5
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            if (r0 == 0) goto La4
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto La4
            java.lang.String r3 = r0.albumId
            if (r3 == 0) goto La4
            com.ss.android.ugc.aweme.vm.LongVideoViewModel r0 = r5.k
            if (r0 == 0) goto La4
            kotlin.Lazy r0 = r0.a
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData r2 = (com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData) r2
            if (r2 == 0) goto La4
            X.0922 r1 = new X.0922
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r6.lvideoBrief
            r6.getAid()
            java.lang.String r0 = "video_finish_recommend"
            r1.<init>(r3, r0)
            r2.postValue(r1)
        La4:
            return
        La5:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r5.LJIJ()
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.vm.RelatedVideoViewModel r0 = X.C092D.LIZIZ(r0)
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0tsK> r0 = r0.d
            java.lang.Object r4 = r0.getValue()
            X.0tsK r4 = (X.C1686330tsK) r4
            if (r4 == 0) goto Lce
            X.0tsL r3 = new X.0tsL
            r3.<init>(r6, r7)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r3.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.a
            r4.b = r0
            r4.a = r1
            java.lang.String r0 = r3.LIZIZ
            r4.f = r0
            r4.g = r2
        Lce:
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext r0 = r5.LJIJ()
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ()
            com.ss.android.ugc.aweme.vm.RelatedVideoViewModel r0 = X.C092D.LIZIZ(r0)
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0tsK> r0 = r0.d
            r0.postValue(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.modules.topBar.more.RelatedDislikeModule.LJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
