package com.ss.android.ugc.aweme.forward.comment.component;

import X.AbstractC1049720dJX;
import X.C1049040dIR;
import X.C1049060dIT;
import X.InterfaceC374110Ees;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes18.dex */
public final class ShareCommentToStoryModule extends UIModule<C1049040dIR, C1049060dIT> {
    public LinearLayout e;
    public DuxCheckBox f;

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommentToStoryModule(C1049060dIT viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        DuxCheckBox duxCheckBox = null;
        this.a.gl1(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1049040dIR) obj).LIZ;
            }
        }, new ShareCommentToStoryModule$initView$2(this, null));
        final AbstractC1049720dJX abstractC1049720dJXMl1 = ((C1049060dIT) this.a).ml1();
        if (abstractC1049720dJXMl1 != null && !abstractC1049720dJXMl1.f) {
            View view = this.d;
            if (view != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x6h);
            } else {
                linearLayout = null;
            }
            this.e = linearLayout;
            View view2 = this.d;
            if (view2 != null) {
                duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x6f);
            }
            this.f = duxCheckBox;
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 2249));
        }
        DuxCheckBox duxCheckBox2 = this.f;
        if (duxCheckBox2 != null) {
            duxCheckBox2.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0dIV
                /* JADX WARN: Removed duplicated region for block: B:49:0x00af  */
                @Override // X.InterfaceC675100QTh
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.bytedance.dux.widget.DuxCheckBox r14, boolean r15) {
                    /*
                        r13 = this;
                        java.lang.String r0 = "buttonView"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        X.0dJX r0 = r1
                        if (r0 == 0) goto Lc
                        r0.getClass()
                    Lc:
                        com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule r2 = r2
                        java.lang.String r6 = "cmt_publish_add_pop_click"
                        VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r0 = r2.a
                        X.0dIT r0 = (X.C1049060dIT) r0
                        X.0dJX r3 = r0.ml1()
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        r5 = 0
                        if (r3 == 0) goto Lba
                        com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r3.d
                        if (r0 == 0) goto Lba
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
                        if (r0 == 0) goto Lba
                        java.lang.String r1 = r0.getGroupIdForMob()
                    L2d:
                        java.lang.String r0 = "group_id"
                        r4.appendParam(r0, r1)
                        if (r3 == 0) goto Lb8
                        com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r3.d
                        if (r0 == 0) goto Lb8
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
                        if (r0 == 0) goto Lb8
                        java.lang.String r1 = r0.getAuthorUid()
                    L42:
                        java.lang.String r0 = "author_id"
                        r4.appendParam(r0, r1)
                        if (r3 == 0) goto Lb6
                        java.lang.String r1 = r3.LIZJ()
                    L4d:
                        java.lang.String r0 = "enter_from"
                        r4.appendParam(r0, r1)
                        if (r15 == 0) goto Lb3
                        java.lang.String r1 = "1"
                    L56:
                        java.lang.String r0 = "to_status"
                        r4.appendParam(r0, r1)
                        VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r0 = r2.a
                        X.0dIT r0 = (X.C1049060dIT) r0
                        X.0dJX r3 = r0.ml1()
                        r2 = 0
                        if (r3 == 0) goto Lb1
                        com.ss.android.ugc.aweme.comment.input.InputContent r0 = r3.LIZIZ()
                        if (r0 == 0) goto Lb1
                        java.util.List<com.ss.android.ugc.aweme.comment.model.ImageModel> r0 = r0.LJFF
                        if (r0 == 0) goto Lb1
                        int r0 = r0.size()
                        if (r0 <= 0) goto Lb1
                        r1 = 1
                    L77:
                        if (r3 == 0) goto L87
                        com.ss.android.ugc.aweme.comment.input.InputContent r0 = r3.LIZIZ()
                        if (r0 == 0) goto L87
                        android.text.Editable r0 = r0.LIZ
                        if (r0 == 0) goto L87
                        java.lang.String r5 = r0.toString()
                    L87:
                        boolean r0 = X.C1020003s3.LIZIZ(r5)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto La9
                        if (r1 == 0) goto Laf
                        r2 = 3
                    L92:
                        java.lang.String r0 = "cmt_type"
                        r4.appendParam(r0, r2)
                        java.util.Map r7 = r4.builder()
                        java.lang.String r8 = "com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule"
                        java.lang.String r9 = "com.ss.android.ugc.aweme.forward.comment.component.ShareCommentToStoryModule"
                        java.lang.String r10 = "mobClickEvent"
                        java.lang.String r11 = "(Z)V"
                        java.lang.String r12 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
                        return
                    La9:
                        if (r1 == 0) goto Lad
                        r2 = 2
                        goto L92
                    Lad:
                        if (r0 == 0) goto L92
                    Laf:
                        r2 = 1
                        goto L92
                    Lb1:
                        r1 = 0
                        goto L77
                    Lb3:
                        java.lang.String r1 = "0"
                        goto L56
                    Lb6:
                        r1 = r5
                        goto L4d
                    Lb8:
                        r1 = r5
                        goto L42
                    Lba:
                        r1 = r5
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1049080dIV.LIZ(com.bytedance.dux.widget.DuxCheckBox, boolean):void");
                }
            });
        }
    }
}
