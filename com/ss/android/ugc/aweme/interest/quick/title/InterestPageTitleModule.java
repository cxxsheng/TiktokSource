package com.ss.android.ugc.aweme.interest.quick.title;

import X.AbstractC2269041Dkp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InterestPageTitleModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "InterestPageTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AbstractC2269041Dkp() { // from class: X.1Dko
            public DuxNormalTitleBar b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustUnbind() {
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
            @Override // X.AbstractC2269041Dkp, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void mustBind(com.ss.android.ugc.aweme.kiwi.model.QModel r5, com.ss.android.ugc.aweme.kiwi.ui.QUIManager r6) {
                /*
                    r4 = this;
                    super.mustBind(r5, r6)
                    if (r6 == 0) goto L9a
                    android.view.View r1 = r6.rootView()
                    if (r1 == 0) goto L9a
                    r0 = 2131380462(0x7f0a48ee, float:1.8381214E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r0 = (com.bytedance.dux.titlebar.DuxNormalTitleBar) r0
                L14:
                    r4.b = r0
                    com.ss.android.ugc.aweme.interest.model.InterestPageParam r0 = r4.a
                    r3 = 0
                    if (r0 == 0) goto L98
                    java.util.List r0 = r0.getInterestLabelList()
                    if (r0 == 0) goto L98
                    int r1 = r0.size()
                    r0 = 1
                    if (r1 != r0) goto L98
                L28:
                    java.lang.String r2 = "发现"
                    if (r0 != 0) goto L77
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r1 = r4.b
                    if (r1 == 0) goto L3e
                    com.ss.android.ugc.aweme.interest.model.InterestPageParam r0 = r4.a
                    if (r0 == 0) goto L3b
                    java.lang.String r0 = r0.getTitle()
                    if (r0 == 0) goto L3b
                    r2 = r0
                L3b:
                    r1.setTitle(r2)
                L3e:
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r1 = r4.b
                    if (r1 == 0) goto L4a
                    X.1Dkm r0 = new X.1Dkm
                    r0.<init>()
                    r1.setOnTitleBarClickListener(r0)
                L4a:
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r0 = r4.b
                    if (r0 == 0) goto L6c
                    android.content.Context r2 = r0.getContext()
                    if (r2 == 0) goto L6c
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r0 = r4.b
                    if (r0 == 0) goto L6c
                    android.widget.ImageView r1 = r0.getEndBtn()
                    if (r1 == 0) goto L6c
                    r0 = 2131100034(0x7f060182, float:1.7812438E38)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
                    android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
                    r1.setImageTintList(r0)
                L6c:
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r1 = r4.b
                    if (r1 == 0) goto L76
                    r0 = 2131242379(0x7f082d8b, float:1.8101148E38)
                    r1.setEndBtnIcon(r0)
                L76:
                    return
                L77:
                    com.bytedance.dux.titlebar.DuxNormalTitleBar r1 = r4.b
                    if (r1 == 0) goto L3e
                    com.ss.android.ugc.aweme.interest.model.InterestPageParam r0 = r4.a
                    if (r0 == 0) goto L94
                    java.util.List r0 = r0.getInterestLabelList()
                    if (r0 == 0) goto L94
                    java.lang.Object r0 = r0.get(r3)
                    com.ss.android.ugc.aweme.interest.InterestLabel r0 = (com.ss.android.ugc.aweme.interest.InterestLabel) r0
                    if (r0 == 0) goto L94
                    java.lang.String r0 = r0.getText()
                    if (r0 == 0) goto L94
                    r2 = r0
                L94:
                    r1.setTitle(r2)
                    goto L3e
                L98:
                    r0 = 0
                    goto L28
                L9a:
                    r0 = 0
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2269031Dko.mustBind(com.ss.android.ugc.aweme.kiwi.model.QModel, com.ss.android.ugc.aweme.kiwi.ui.QUIManager):void");
            }
        });
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestPageTitleModule(View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
