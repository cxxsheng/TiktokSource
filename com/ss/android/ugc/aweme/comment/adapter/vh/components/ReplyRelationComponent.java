package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1033910cu2;
import X.AbstractC1040350d4Q;
import X.C1037100czB;
import X.C1038390d1G;
import X.C1039340d2n;
import X.C1039470d30;
import X.C1043930dAC;
import X.InterfaceC1040120d43;
import X.InterfaceC961310b0w;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ReplyRelationComponent extends AbstractC1040350d4Q<C1039340d2n> {
    public final int LJI;
    public final int LJII;
    public ViewGroup LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public ImageView LJIIJJI;
    public TextView LJIIL;
    public Comment LJIILIIL;
    public CommentItemViewState LJIILJJIL;
    public List<TextView> LJIILL;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        LJIJ(new ALambdaS247S0300000_24(this, (ReplyRelationComponent) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<String>) 5));
    }

    public ReplyRelationComponent() {
        boolean z;
        float screenWidth;
        float fDip2Px;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        Context contextLJIIIZ;
        CommentOrientationViewModel commentOrientationViewModel;
        CommentOrientationViewModel commentOrientationViewModel2;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LJI = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 18.0f);
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null && (commentOrientationViewModel2 = vHSharedDataComponentLIZIZ2.LJIIJJI) != null && commentOrientationViewModel2.dl1()) {
            z = true;
        } else {
            z = false;
        }
        if (z || ((vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (commentOrientationViewModel = vHSharedDataComponentLIZIZ.LJIIJJI) != null && commentOrientationViewModel.e)) {
            screenWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
            fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), 132.0f);
        } else {
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                contextLJIIIZ = vHSharedDataComponentLIZIZ3.LJIIIZ();
            } else {
                contextLJIIIZ = null;
            }
            screenWidth = CommentHelper.LIZJ(contextLJIIIZ, true);
            fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), 132.0f);
        }
        this.LJII = (int) (screenWidth - fDip2Px);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        String strLJJIIJ;
        String strLJJIIJZLJL;
        String strLJJIFFI;
        String str;
        TextView textView;
        TextView textView2;
        TextView textView3;
        C1039340d2n state = (C1039340d2n) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        String str2 = null;
        if (!state.LIZ) {
            TextView textView4 = this.LJIIJ;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            ImageView imageView = this.LJIIJJI;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            List<TextView> list = this.LJIILL;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }
            }
        } else {
            ImageView imageView2 = this.LJIIJJI;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            List<TextView> list2 = this.LJIILL;
            if (list2 != null) {
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    View view2 = (View) it2.next();
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
            } else {
                strLJJIIJ = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null) {
                strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
            } else {
                strLJJIIJZLJL = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                strLJJIFFI = vHSharedDataComponentLIZIZ3.LJJIFFI();
            } else {
                strLJJIFFI = null;
            }
            CommentItemViewState commentItemViewState = this.LJIILJJIL;
            TextView textView5 = this.LJIIJ;
            CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
            if (commentItemViewState instanceof InterfaceC1040120d43) {
                C1037100czB.LIZJ(strLJJIIJ, strLJJIIJZLJL, strLJJIFFI, commentItemViewState.getComment(), textView5, commentColorModeLIZ);
            }
        }
        C1039340d2n c1039340d2n = (C1039340d2n) this.LIZLLL;
        if (c1039340d2n != null) {
            str = c1039340d2n.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, state.LIZIZ) && (textView3 = this.LJIIIZ) != null) {
            textView3.setText(state.LIZIZ);
        }
        C1039340d2n c1039340d2n2 = (C1039340d2n) this.LIZLLL;
        if (c1039340d2n2 != null) {
            str2 = c1039340d2n2.LIZJ;
        }
        if (!Intrinsics.areEqual(str2, state.LIZJ) && (textView2 = this.LJIIL) != null) {
            textView2.setText(state.LIZJ);
        }
        if (state.LIZ && !Intrinsics.areEqual(this.LIZLLL, state) && (textView = this.LJIIIZ) != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0Wo9
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
                /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 270
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC838500Wo9.run():void");
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r6 = 0
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r10 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r10
            if (r10 == 0) goto L4d
            com.ss.android.ugc.aweme.comment.model.Comment r2 = r10.getComment()
        Ld:
            r9.LJIILJJIL = r10
            r9.LJIILIIL = r2
            java.lang.String r8 = ""
            java.lang.String r7 = ""
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r9)
            if (r0 == 0) goto L4a
            X.0d2h r0 = r0.LJII
            if (r0 == 0) goto L4a
            boolean r1 = r0.LIZIZ(r2)
            r0 = 1
            if (r1 != r0) goto L4a
            r3 = 1
        L27:
            java.lang.String r4 = ""
            if (r2 == 0) goto L46
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            if (r0 == 0) goto L46
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r0, r4)
            if (r0 == 0) goto L46
            r4 = r0
        L38:
            java.lang.String r5 = r2.getReplyToUserName()
            java.lang.String r6 = r2.getLabelText()
        L40:
            X.0d2n r2 = new X.0d2n
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
        L46:
            if (r2 != 0) goto L38
            r5 = r6
            goto L40
        L4a:
            r3 = 0
            goto L27
        L4c:
            r10 = r6
        L4d:
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, final RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v2j);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0qd_res_0x7f0aadf9);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v2d);
        this.LJIIJJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v2k);
        this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0qe_res_0x7f0aadfa);
        TextView textView = this.LJIIIZ;
        if (textView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new AbstractC1033910cu2() { // from class: X.0d2l
                @Override // X.AbstractC1033910cu2
                public final void LIZLLL(View view) {
                    VideoCommentPageParam videoCommentPageParamLJJIIZI;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Comment comment = this.a.LJIILIIL;
                    if (comment != null && !comment.getBlockAvatar() && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this.a)) != null) {
                        Comment comment2 = this.a.LJIILIIL;
                        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                        vHSharedDataComponentLIZIZ.LJJIJIIJIL(view, comment2, 1, "click_comment_name", false, true);
                    }
                    ReplyRelationComponent replyRelationComponent = this.a;
                    Comment comment3 = replyRelationComponent.LJIILIIL;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(replyRelationComponent);
                    CommentRoot<?> commentRootLJJIII = null;
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ2.LJJIIZI();
                    } else {
                        videoCommentPageParamLJJIIZI = null;
                    }
                    VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this.a);
                    if (vHSharedDataComponentLIZIZ3 != null) {
                        commentRootLJJIII = vHSharedDataComponentLIZIZ3.LJJIII();
                    }
                    C1035680cwt.LIZ(comment3, videoCommentPageParamLJJIIZI, commentRootLJJIII, "user_info");
                }
            });
        }
        TextView textView2 = this.LJIIL;
        if (textView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, new AbstractC1033910cu2() { // from class: X.0d3I
                /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x01fa  */
                /* JADX WARN: Removed duplicated region for block: B:114:0x0222  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x0224  */
                /* JADX WARN: Removed duplicated region for block: B:116:0x0226  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x0229  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x022b  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x022d  */
                /* JADX WARN: Removed duplicated region for block: B:120:0x0230  */
                /* JADX WARN: Removed duplicated region for block: B:121:0x0233  */
                /* JADX WARN: Removed duplicated region for block: B:123:0x0239  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x0185  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x01a4  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x01b1  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x01bc  */
                @Override // X.AbstractC1033910cu2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(android.view.View r22) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 848
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1039650d3I.LIZLLL(android.view.View):void");
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        this.LJIILL = arrayList;
        arrayList.add(this.LJIIIZ);
        List<TextView> list = this.LJIILL;
        if (list != null) {
            ((ArrayList) list).add(this.LJIIL);
        }
        List<Integer> list2 = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LJFF(LJIIJJI())) {
            if (C1038390d1G.LJ(this)) {
                List<TextView> list3 = this.LJIILL;
                if (list3 != null) {
                    for (TextView textView3 : list3) {
                        if (textView3 != null) {
                            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
                        }
                    }
                }
                ImageView imageView = this.LJIIJJI;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f08085f);
                }
                ImageView imageView2 = this.LJIIJJI;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f080862);
                }
            } else if (C1038390d1G.LIZLLL(this)) {
                List<TextView> list4 = this.LJIILL;
                if (list4 != null) {
                    for (TextView textView4 : list4) {
                        if (textView4 != null) {
                            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060097));
                        }
                    }
                }
                ImageView imageView3 = this.LJIIJJI;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f080860);
                }
                ImageView imageView4 = this.LJIIJJI;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f080863);
                }
            } else {
                ImageView imageView5 = this.LJIIJJI;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f080864);
                }
            }
            List<TextView> list5 = this.LJIILL;
            if (list5 != null) {
                Iterator<TextView> it = list5.iterator();
                while (it.hasNext()) {
                    C1043930dAC.LJ(it.next(), C1038390d1G.LIZ(this));
                }
                return;
            }
            return;
        }
        if (C1038390d1G.LJ(this)) {
            List<TextView> list6 = this.LJIILL;
            if (list6 != null) {
                for (TextView textView5 : list6) {
                    if (textView5 != null) {
                        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
                    }
                }
            }
            ImageView imageView6 = this.LJIIJJI;
            if (imageView6 != null) {
                imageView6.setImageResource(R.drawable.__res_0x7f08085f);
                return;
            }
            return;
        }
        if (C1038390d1G.LIZLLL(this)) {
            List<TextView> list7 = this.LJIILL;
            if (list7 != null) {
                for (TextView textView6 : list7) {
                    if (textView6 != null) {
                        textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060097));
                    }
                }
            }
            ImageView imageView7 = this.LJIIJJI;
            if (imageView7 != null) {
                imageView7.setImageResource(R.drawable.__res_0x7f080860);
            }
        }
    }
}
