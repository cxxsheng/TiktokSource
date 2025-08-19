package com.ss.android.ugc.aweme.comment.adapter;

import X.C1037980d0b;
import X.C1041280d5v;
import X.C1043200d91;
import X.C1043270d98;
import X.C1043410d9M;
import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045080dC3;
import X.C1052960dOl;
import X.C1056400dUJ;
import X.C1307304xI;
import X.C19452010wl;
import X.InterfaceC1036430cy6;
import X.InterfaceC1041650d6W;
import X.InterfaceC1043190d90;
import X.InterfaceC1053450dPY;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class CommentStatusViewHolder extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<C1043270d98> {
    public String A;
    public LinearLayout B;
    public SmartImageView C;
    public DmtTextView D;
    public DmtTextView E;
    public ImageView F;
    public DuxButton G;
    public LinearLayout H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public CommentRoot<?> f8951J;
    public LinearLayout K;
    public ImageView L;
    public DmtTextView M;
    public DmtTextView N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS162S0100000_24 f8952O;
    public final DmtStatusView a;
    public final Context b;
    public DmtStatusView.Builder c;
    public TextView d;
    public View e;
    public VideoCommentPageParam f;
    public final FragmentActivity g;
    public final C1043750d9u h;
    public final LifecycleOwner i;
    public final CommentColorViewModel j;
    public final Lazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f8953m;
    public C1043270d98 n;
    public final InterfaceC1043190d90 o;
    public final InterfaceC1036430cy6 p;
    public LinearLayout q;
    public ImageView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtTextView f8954t;
    public DuxButton u;
    public LinearLayout v;
    public ImageView w;
    public DmtTextView x;
    public DmtTextView y;
    public DuxButton z;

    public static int k2(int i, boolean z) {
        return i != 0 ? i != 1 ? z ? R.drawable.__res_0x7f080816 : R.drawable.__res_0x7f080815 : z ? R.drawable.__res_0x7f080816 : R.drawable.__res_0x7f080815 : z ? R.drawable.__res_0x7f080821 : R.drawable.__res_0x7f080820;
    }

    public final CommentColorMode i2() {
        CommentColorMode commentColorModeYk1;
        CommentColorViewModel commentColorViewModel = this.j;
        if (commentColorViewModel == null || (commentColorModeYk1 = commentColorViewModel.Yk1()) == null) {
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorModeYk1;
    }

    public final RecyclerView l2() {
        CommentViewDelegate commentViewDelegate;
        boolean z = C1044770dBY.LIZ;
        LifecycleOwner lifecycleOwner = this.i;
        C1043750d9u c1043750d9u = this.h;
        if (c1043750d9u != null) {
            commentViewDelegate = c1043750d9u.F;
        } else {
            commentViewDelegate = null;
        }
        return C1044770dBY.LJ(lifecycleOwner, commentViewDelegate);
    }

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        CommentListStatus commentListStatus;
        MutableLiveData<Boolean> mutableLiveData;
        C1043750d9u c1043750d9u = this.h;
        if (c1043750d9u != null && (mutableLiveData = c1043750d9u.y) != null) {
            mutableLiveData.removeObserver(this.f8952O);
        }
        EventBusWrapper.unregister(this);
        C1043270d98 c1043270d98 = this.n;
        if (c1043270d98 != null && (commentListStatus = c1043270d98.LIZ) != null && C1043410d9M.LIZ[commentListStatus.ordinal()] == 7) {
            this.a.reset();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2() {
        /*
            r3 = this;
            android.widget.LinearLayout r0 = r3.B
            if (r0 != 0) goto L7d
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter.LIZ
            androidx.fragment.app.FragmentActivity r1 = r3.g
            java.lang.String r0 = "comment_item_status"
            boolean r0 = com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter.LIZ(r1, r0)
            r2 = 2131559458(0x7f0d0422, float:1.874426E38)
            r1 = 0
            if (r0 == 0) goto L88
            androidx.fragment.app.FragmentActivity r0 = r3.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.view.View r2 = com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter.LIZIZ(r2, r0)
            boolean r0 = r2 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L99
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
        L23:
            r3.B = r2
            if (r2 == 0) goto L86
            r0 = 2131375476(0x7f0a3574, float:1.83711E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
        L30:
            r3.C = r0
            android.widget.LinearLayout r2 = r3.B
            if (r2 == 0) goto L84
            r0 = 2131375472(0x7f0a3570, float:1.8371093E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
        L3f:
            r3.F = r0
            android.widget.LinearLayout r2 = r3.B
            if (r2 == 0) goto L82
            r0 = 2131375474(0x7f0a3572, float:1.8371097E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
        L4e:
            r3.D = r0
            android.widget.LinearLayout r2 = r3.B
            if (r2 == 0) goto L80
            r0 = 2131375480(0x7f0a3578, float:1.8371109E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
        L5d:
            r3.E = r0
            android.widget.LinearLayout r2 = r3.B
            if (r2 == 0) goto L7e
            r0 = 2131375473(0x7f0a3571, float:1.8371095E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.dux.button.DuxButton r0 = (com.bytedance.dux.button.DuxButton) r0
        L6c:
            r3.G = r0
            android.widget.LinearLayout r2 = r3.B
            if (r2 == 0) goto L7b
            r0 = 2131375475(0x7f0a3573, float:1.8371099E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
        L7b:
            r3.H = r1
        L7d:
            return
        L7e:
            r0 = r1
            goto L6c
        L80:
            r0 = r1
            goto L5d
        L82:
            r0 = r1
            goto L4e
        L84:
            r0 = r1
            goto L3f
        L86:
            r0 = r1
            goto L30
        L88:
            android.content.Context r0 = r3.b
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r2 = r0.inflate(r2, r1)
            boolean r0 = r2 instanceof android.widget.LinearLayout
            if (r0 == 0) goto L99
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            goto L23
        L99:
            r2 = r1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.o2():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2() {
        /*
            r13 = this;
            androidx.fragment.app.FragmentActivity r0 = r13.g
            X.0dDI r0 = X.C1042830d8Q.LIZIZ(r0)
            if (r0 == 0) goto L9f
            boolean r1 = r0.f
            r0 = 1
            if (r1 != r0) goto L9f
        Ld:
            r2 = 0
            if (r0 == 0) goto L83
            androidx.fragment.app.FragmentActivity r0 = r13.g
            X.0dDI r0 = X.C1042830d8Q.LIZIZ(r0)
            if (r0 == 0) goto L21
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r0.o
            if (r1 == 0) goto L21
            java.lang.String r0 = ""
            r1.setValue(r0)
        L21:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r13.f
            if (r0 == 0) goto L81
            java.lang.String r5 = r0.getEnterFrom()
        L29:
            X.0d9u r0 = r13.h
            if (r0 == 0) goto L7f
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.comment.root.CommentRoot<?>> r0 = r0.a
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = (com.ss.android.ugc.aweme.comment.root.CommentRoot) r0
            if (r0 == 0) goto L7f
            java.lang.String r4 = r0.LIZ
        L3b:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r13.f
            if (r0 == 0) goto L7d
            java.lang.String r3 = r0.getAuthorUid()
        L43:
            X.0d9u r0 = r13.h
            if (r0 == 0) goto L49
            java.lang.Exception r2 = r0.Q
        L49:
            int r0 = X.C1053410dPU.LIZIZ(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r6 = "click_refresh_comment_board"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r1.appendParam(r0, r5)
            java.lang.String r0 = "group_id"
            r1.appendParam(r0, r4)
            java.lang.String r0 = "author_id"
            r1.appendParam(r0, r3)
            java.lang.String r0 = "error_code"
            r1.appendParam(r0, r2)
            java.util.Map r7 = r1.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.comment.statistics.CommentLoadStatistics"
            java.lang.String r9 = "com.ss.android.ugc.aweme.comment.statistics.CommentLoadStatistics"
            java.lang.String r10 = "sendLoadFailRetry"
            java.lang.String r11 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V"
            java.lang.String r12 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L7d:
            r3 = r2
            goto L43
        L7f:
            r4 = r2
            goto L3b
        L81:
            r5 = r2
            goto L29
        L83:
            X.0d9u r0 = r13.h
            if (r0 == 0) goto L21
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r0.c
            if (r1 == 0) goto L21
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.comment.root.CommentRoot<?>> r0 = r0.a
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = (com.ss.android.ugc.aweme.comment.root.CommentRoot) r0
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.LIZ
        L99:
            r1.setValue(r0)
            goto L21
        L9d:
            r0 = r2
            goto L99
        L9f:
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.r2():void");
    }

    @Override // X.InterfaceC1041650d6W
    public final void onBind(C1043270d98 c1043270d98) {
        m2(this.n);
        u2(this.itemView, this.n);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onMutualDiggDataReady(C1043200d91 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        h2(true);
    }

    public final void s2(View view) {
        DmtStatusView.Builder builder = this.c;
        if (builder != null && this.a != null) {
            Intrinsics.checkNotNull(builder);
            builder.setEmptyView(view);
            this.a.setBuilder(this.c);
            this.a.reset();
            this.a.showEmpty();
        }
    }

    public final void h2(boolean z) {
        String groupId;
        C1043750d9u c1043750d9u;
        CommentZeroPanelInfo commentZeroPanelInfo;
        DuxButton duxButton;
        InterfaceC1053450dPY interfaceC1053450dPYLJ = C19452010wl.LIZIZ.LJ();
        VideoCommentPageParam videoCommentPageParam = this.f;
        if (videoCommentPageParam == null || (groupId = videoCommentPageParam.getGroupId()) == null) {
            groupId = "";
        }
        if (interfaceC1053450dPYLJ.LJFF(groupId) && (duxButton = this.G) != null && duxButton.getVisibility() == 0) {
            DuxButton duxButton2 = this.G;
            if (duxButton2 != null) {
                ViewExtensionsKt.makeGone(duxButton2);
                return;
            }
            return;
        }
        if (!z || (c1043750d9u = this.h) == null || (commentZeroPanelInfo = c1043750d9u.V) == null) {
            return;
        }
        t2(commentZeroPanelInfo);
    }

    public final Drawable j2(CommentZeroPanelInfo commentZeroPanelInfo) {
        int iIntValue;
        int i = C1043410d9M.LIZIZ[i2().ordinal()];
        boolean z = true;
        int iIntValue2 = 1;
        if (i != 1 && i != 2) {
            if (i == 3) {
                Context context = this.b;
                Integer zeroPanelStyle = commentZeroPanelInfo.getZeroPanelStyle();
                if (zeroPanelStyle != null) {
                    iIntValue2 = zeroPanelStyle.intValue();
                }
                return ContextCompat.getDrawable(context, k2(iIntValue2, TiktokSkinHelper.isNightMode()));
            }
            throw new NoWhenBranchMatchedException();
        }
        Context context2 = this.b;
        Integer zeroPanelStyle2 = commentZeroPanelInfo.getZeroPanelStyle();
        if (zeroPanelStyle2 != null) {
            iIntValue = zeroPanelStyle2.intValue();
        } else {
            iIntValue = 1;
        }
        if (i2() != CommentColorMode.MODE_DARK) {
            z = false;
        }
        return ContextCompat.getDrawable(context2, k2(iIntValue, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(java.lang.String r12) {
        /*
            r11 = this;
            X.0d96 r2 = new X.0d96
            java.lang.String r4 = "button"
            X.0d9u r1 = r11.h
            r10 = 0
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo r5 = r1.V
        Lb:
            boolean r0 = X.C1044770dBY.LIZ
            if (r0 == 0) goto L58
            X.0d92 r1 = X.InterfaceC1043310d9C.F2
            androidx.lifecycle.LifecycleOwner r0 = r11.i
            r1.getClass()
            X.0d9C r0 = X.C1043210d92.LIZ(r0)
            if (r0 == 0) goto L6d
            java.util.List r0 = r0.im()
            if (r0 == 0) goto L6d
            int r0 = X.C1043910dAA.LIZJ(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L2a:
            X.0d9u r0 = r11.h
            if (r0 == 0) goto L56
            java.lang.Integer r0 = r0.W
            if (r0 == 0) goto L56
            int r7 = r0.intValue()
        L36:
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8 = r11.f8951J
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r11.f
            if (r0 == 0) goto L54
            java.lang.String r9 = r0.getEnterFrom()
        L40:
            X.0d9u r0 = r11.h
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo r0 = r0.V
            if (r0 == 0) goto L4c
            java.lang.String r10 = r0.getZeroPanelText()
        L4c:
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            X.C1043240d95.LIZ(r2)
            return
        L54:
            r9 = r10
            goto L40
        L56:
            r7 = 0
            goto L36
        L58:
            if (r1 == 0) goto L6d
            com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r0 = r1.F
            if (r0 == 0) goto L6d
            java.util.List r0 = r0.LIZJ()
            if (r0 == 0) goto L6d
            int r0 = X.C1043910dAA.LIZJ(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            goto L2a
        L6d:
            r6 = r10
            goto L2a
        L6f:
            r5 = r10
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.p2(java.lang.String):void");
    }

    public final void q2(CommentRoot<?> commentRoot) {
        String zeroPanelBiz;
        C1043750d9u c1043750d9u;
        CommentZeroPanelInfo commentZeroPanelInfo;
        String groupId;
        CommentZeroPanelInfo commentZeroPanelInfo2;
        if (commentRoot != null) {
            this.f8951J = commentRoot;
            if (System.currentTimeMillis() - this.I >= 500 || this.I == 0) {
                C1043750d9u c1043750d9u2 = this.h;
                String uid = null;
                if (c1043750d9u2 != null && (commentZeroPanelInfo2 = c1043750d9u2.V) != null) {
                    zeroPanelBiz = commentZeroPanelInfo2.getZeroPanelBiz();
                } else {
                    zeroPanelBiz = null;
                }
                if (Intrinsics.areEqual(zeroPanelBiz, "anti_cyber_violence")) {
                    VideoCommentPageParam videoCommentPageParam = this.f;
                    if (videoCommentPageParam != null) {
                        groupId = videoCommentPageParam.getGroupId();
                    } else {
                        groupId = null;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("item_id", groupId);
                    User userLIZIZ = commentRoot.LIZIZ();
                    if (userLIZIZ != null) {
                        uid = userLIZIZ.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", uid);
                    commentRoot.LIZIZ();
                    eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    if (curUserId == null) {
                        curUserId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("user_id", curUserId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("no_comment_violence_protect_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.ZeroCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.ZeroCommentStatistics", "mobCommentZeroPanelAntiCyberViolenceShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", ProfileManager.VERSION);
                } else if (Intrinsics.areEqual(zeroPanelBiz, "default") && (c1043750d9u = this.h) != null && (commentZeroPanelInfo = c1043750d9u.V) != null && commentZeroPanelInfo.getZeroPanelBtnText() != null && !C1052960dOl.LJFF()) {
                    p2("show");
                }
            }
        }
        this.I = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2(final com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo r11) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.t2(com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(X.C1043270d98 r15) {
        /*
            Method dump skipped, instructions count: 1502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.m2(X.0d98):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u2(android.view.View r9, X.C1043270d98 r10) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentStatusViewHolder.u2(android.view.View, X.0d98):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public CommentStatusViewHolder(DmtStatusView statusView, Fragment fragment) {
        FragmentActivity activity;
        C1043750d9u c1043750d9uLIZIZ;
        TextView textView;
        ?? r10;
        View viewInflate;
        LinearLayout linearLayout;
        ImageView imageView;
        DuxButton duxButton;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        boolean z;
        super(statusView);
        Fragment fragment2 = fragment;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        this.a = statusView;
        Context context = statusView.getContext();
        this.b = context;
        if (fragment2 == null || (activity = fragment2.getActivity()) == null) {
            Context context2 = statusView.getContext();
            if (context2 instanceof FragmentActivity) {
                activity = (FragmentActivity) context2;
            } else {
                activity = null;
            }
        }
        this.g = activity;
        if (fragment2 != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment2);
        } else if (activity != null) {
            Intrinsics.checkNotNull(activity);
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        } else {
            c1043750d9uLIZIZ = null;
        }
        this.h = c1043750d9uLIZIZ;
        fragment2 = fragment2 == null ? activity : fragment2;
        this.i = fragment2;
        this.j = C1041280d5v.LIZIZ(activity);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 209));
        this.k = lazy;
        this.A = "";
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 20);
        this.f8952O = aObjectS162S0100000_24;
        AObjectS162S0100000_24 aObjectS162S0100000_242 = new AObjectS162S0100000_24(this, 18);
        AObjectS162S0100000_24 aObjectS162S0100000_243 = new AObjectS162S0100000_24(this, 19);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(statusView, new ViewGroup.LayoutParams(-1, -1));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(activity);
        if (this.q == null) {
            if (CommentInflateCommitter.LIZ(activity, "comment_item_status")) {
                Intrinsics.checkNotNull(activity);
                linearLayout = (LinearLayout) CommentInflateCommitter.LIZIZ(R.layout.__res_0x7f0d048c, activity);
            } else {
                linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d048c, (ViewGroup) null);
            }
            this.q = linearLayout;
            if (linearLayout != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.pv9);
            } else {
                imageView = null;
            }
            this.r = imageView;
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.pv8);
            } else {
                duxButton = null;
            }
            this.u = duxButton;
            LinearLayout linearLayout3 = this.q;
            if (linearLayout3 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.pv_);
            } else {
                dmtTextView = null;
            }
            this.s = dmtTextView;
            LinearLayout linearLayout4 = this.q;
            if (linearLayout4 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.pv__res_0x7f0a698e);
            } else {
                dmtTextView2 = null;
            }
            this.f8954t = dmtTextView2;
            DuxButton duxButton2 = this.u;
            if (duxButton2 != null) {
                duxButton2.setText(R.string.__res_0x7f115411);
            }
            DmtTextView dmtTextView3 = this.s;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(R.string.__res_0x7f115417);
            }
            DmtTextView dmtTextView4 = this.f8954t;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(R.string.__res_0x7f110a27);
            }
            DuxButton duxButton3 = this.u;
            if (duxButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS40S0100000_2(this, 1602));
            }
            LinearLayout linearLayout5 = this.q;
            if (linearLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout5, new ACListenerS40S0100000_2(this, 1603));
            }
            DmtTextView dmtTextView5 = this.s;
            ViewGroup.LayoutParams layoutParams4 = dmtTextView5 != null ? dmtTextView5.getLayoutParams() : null;
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
            DuxButton duxButton4 = this.u;
            if (duxButton4 != null) {
                layoutParams = duxButton4.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams;
            DmtTextView dmtTextView6 = this.f8954t;
            if (dmtTextView6 != null) {
                layoutParams2 = dmtTextView6.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams2;
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                layoutParams3 = imageView2.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams3;
            CommentOrientationViewModel commentOrientationViewModel = (CommentOrientationViewModel) lazy.getValue();
            if (commentOrientationViewModel != null && commentOrientationViewModel.dl1()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ImageView imageView3 = this.r;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                DmtTextView dmtTextView7 = this.f8954t;
                if (dmtTextView7 != null) {
                    dmtTextView7.setVisibility(0);
                }
                DmtTextView dmtTextView8 = this.f8954t;
                if (dmtTextView8 != null) {
                    dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060095));
                }
                int i = Constants.LJJII;
                layoutParams7.leftMargin = i;
                int i2 = Constants.LJIJI;
                layoutParams7.rightMargin = i2;
                DmtTextView dmtTextView9 = this.f8954t;
                if (dmtTextView9 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView9, layoutParams7);
                }
                DmtTextView dmtTextView10 = this.f8954t;
                if (dmtTextView10 != null) {
                    dmtTextView10.setTextSize(2, 17.0f);
                }
                layoutParams5.topMargin = Constants.LJIIIZ;
                layoutParams5.leftMargin = i;
                layoutParams5.rightMargin = i2;
                DmtTextView dmtTextView11 = this.s;
                if (dmtTextView11 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView11, layoutParams5);
                }
                layoutParams6.topMargin = Constants.LJIILL;
                layoutParams6.leftMargin = Constants.LJJIIJ;
                layoutParams6.rightMargin = Constants.LJJ;
                DuxButton duxButton5 = this.u;
                if (duxButton5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton5, layoutParams6);
                }
            } else {
                LinearLayout linearLayout6 = this.q;
                if (linearLayout6 != null) {
                    linearLayout6.setGravity(17);
                }
                ImageView imageView4 = this.r;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                int i3 = Constants.LJJ;
                layoutParams8.leftMargin = i3;
                layoutParams8.rightMargin = i3;
                ImageView imageView5 = this.r;
                if (imageView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, layoutParams8);
                }
                DmtTextView dmtTextView12 = this.f8954t;
                if (dmtTextView12 != null) {
                    dmtTextView12.setVisibility(8);
                }
                layoutParams5.leftMargin = i3;
                layoutParams5.rightMargin = i3;
                DmtTextView dmtTextView13 = this.s;
                if (dmtTextView13 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView13, layoutParams5);
                }
                layoutParams6.topMargin = Constants.LJIJ;
                int i4 = Constants.LJJI;
                layoutParams6.leftMargin = i4;
                layoutParams6.rightMargin = i4;
                DuxButton duxButton6 = this.u;
                if (duxButton6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton6, layoutParams6);
                }
            }
            int i5 = C1043410d9M.LIZIZ[i2().ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        ImageView imageView6 = this.r;
                        if (imageView6 != null) {
                            imageView6.setImageResource(R.drawable.__res_0x7f0840bf);
                        }
                        DmtTextView dmtTextView14 = this.s;
                        if (dmtTextView14 != null) {
                            dmtTextView14.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
                        }
                        DuxButton duxButton7 = this.u;
                        if (duxButton7 != null) {
                            duxButton7.setBackgroundTintList(context.getResources().getColorStateList(R.color.BGInput));
                        }
                        DuxButton duxButton8 = this.u;
                        if (duxButton8 != null) {
                            duxButton8.setTextColor(context.getResources().getColorStateList(R.color.TextPrimary));
                        }
                    }
                } else {
                    ImageView imageView7 = this.r;
                    if (imageView7 != null) {
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        imageView7.setImageDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
                    }
                    DmtTextView dmtTextView15 = this.s;
                    if (dmtTextView15 != null) {
                        dmtTextView15.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060097));
                    }
                    DuxButton duxButton9 = this.u;
                    if (duxButton9 != null) {
                        duxButton9.setBackgroundTintList(context.getResources().getColorStateList(R.color.__res_0x7f060078));
                    }
                    DuxButton duxButton10 = this.u;
                    if (duxButton10 != null) {
                        duxButton10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060095));
                    }
                }
            } else {
                ImageView imageView8 = this.r;
                if (imageView8 != null) {
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    imageView8.setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf));
                }
                DmtTextView dmtTextView16 = this.s;
                if (dmtTextView16 != null) {
                    dmtTextView16.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse3));
                }
                DuxButton duxButton11 = this.u;
                if (duxButton11 != null) {
                    duxButton11.setBackgroundTintList(context.getResources().getColorStateList(R.color.BGInputReverse));
                }
                DuxButton duxButton12 = this.u;
                if (duxButton12 != null) {
                    duxButton12.setTextColor(context.getResources().getColorStateList(R.color.TextReverse));
                }
            }
        }
        LinearLayout linearLayout7 = this.q;
        Intrinsics.checkNotNull(linearLayout7);
        builderCreateDefaultBuilder.setErrorView(linearLayout7);
        if (this.d == null) {
            TextView textView2 = new TextView(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams(-1, -1));
            textView2.setGravity(17);
            Intrinsics.checkNotNull(activity);
            textView2.setText(activity.getString(R.string.__res_0x7f1116bb));
            this.d = textView2;
        }
        CommentColorMode commentColorModeI2 = i2();
        int[] iArr = C1043410d9M.LIZIZ;
        int i6 = iArr[commentColorModeI2.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    TextView textView3 = this.d;
                    Intrinsics.checkNotNull(textView3);
                    Intrinsics.checkNotNull(activity);
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060187));
                }
            } else {
                TextView textView4 = this.d;
                Intrinsics.checkNotNull(textView4);
                Intrinsics.checkNotNull(activity);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060098));
            }
        } else {
            TextView textView5 = this.d;
            Intrinsics.checkNotNull(textView5);
            Intrinsics.checkNotNull(activity);
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060192));
        }
        TextView textView6 = this.d;
        Intrinsics.checkNotNull(textView6);
        builderCreateDefaultBuilder.LJFF(textView6);
        if (this.e == null) {
            if (CommentInflateCommitter.LIZ(activity, "comment_item_status")) {
                Intrinsics.checkNotNull(activity);
                viewInflate = CommentInflateCommitter.LIZIZ(R.layout.__res_0x7f0d0441, activity);
                textView = null;
            } else {
                textView = null;
                viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0441, (ViewGroup) null);
            }
            this.e = viewInflate;
        } else {
            textView = null;
        }
        View view = this.e;
        if (view != null) {
            r10 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jgc);
        } else {
            r10 = textView;
        }
        View view2 = this.e;
        textView = view2 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jgd) : textView;
        int i7 = iArr[i2().ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    if (r10 != 0) {
                        r10.setImageResource(R.drawable.__res_0x7f080869);
                    }
                    if (textView != null) {
                        Intrinsics.checkNotNull(activity);
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060187));
                    }
                }
            } else {
                if (r10 != 0) {
                    r10.setImageResource(R.drawable.__res_0x7f08086a);
                }
                if (textView != null) {
                    Intrinsics.checkNotNull(activity);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060098));
                }
            }
        } else {
            if (r10 != 0) {
                r10.setImageResource(R.drawable.__res_0x7f08086b);
            }
            if (textView != null) {
                Intrinsics.checkNotNull(activity);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060192));
            }
        }
        View view3 = this.e;
        Intrinsics.checkNotNull(view3);
        builderCreateDefaultBuilder.LJII(view3);
        builderCreateDefaultBuilder.setColorMode(0);
        this.c = builderCreateDefaultBuilder;
        statusView.setBuilder(builderCreateDefaultBuilder);
        if (fragment2 != null) {
            if (c1043750d9uLIZIZ != null) {
                MutableLiveData<C1043270d98> mutableLiveData = c1043750d9uLIZIZ.d;
                if (mutableLiveData != null) {
                    Intrinsics.checkNotNull(fragment2);
                    mutableLiveData.observe(fragment2, aObjectS162S0100000_243);
                }
                MutableLiveData<VideoCommentPageParam> mutableLiveData2 = c1043750d9uLIZIZ.b;
                if (mutableLiveData2 != null) {
                    Intrinsics.checkNotNull(fragment2);
                    mutableLiveData2.observe(fragment2, new C1307304xI(new ALambdaS908S0100000_24(this, 142)));
                }
                MutableLiveData<Boolean> mutableLiveData3 = c1043750d9uLIZIZ.y;
                if (mutableLiveData3 != null) {
                    Intrinsics.checkNotNull(fragment2);
                    mutableLiveData3.observe(fragment2, aObjectS162S0100000_24);
                }
                MutableLiveData<Integer> mutableLiveData4 = c1043750d9uLIZIZ.A;
                if (mutableLiveData4 != null) {
                    Intrinsics.checkNotNull(fragment2);
                    mutableLiveData4.observe(fragment2, aObjectS162S0100000_242);
                }
            }
            if (!C1045080dC3.LIZ(this.itemView.getContext())) {
                Intrinsics.checkNotNull(fragment2);
                this.p = (InterfaceC1036430cy6) C1056400dUJ.LIZ(InterfaceC1036430cy6.class, fragment2);
            } else {
                Intrinsics.checkNotNull(fragment2);
                this.o = (InterfaceC1043190d90) C1056400dUJ.LIZ(InterfaceC1043190d90.class, fragment2);
            }
            Lifecycle lifecycle = fragment2.getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0d8P
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        EventBusWrapper.unregister(this.a);
                    }
                });
            }
        }
        RecyclerView recyclerViewL2 = l2();
        if (recyclerViewL2 != null) {
            recyclerViewL2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0d8u
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view4, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                    int iIntValue;
                    MutableLiveData<Integer> mutableLiveData5;
                    Integer value;
                    int i16 = i15 - i12;
                    CommentStatusViewHolder commentStatusViewHolder = this.a;
                    if (commentStatusViewHolder.l != i16) {
                        C1043750d9u c1043750d9u = commentStatusViewHolder.h;
                        if (c1043750d9u != null && (mutableLiveData5 = c1043750d9u.A) != null && (value = mutableLiveData5.getValue()) != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue > i16) {
                            CommentStatusViewHolder commentStatusViewHolder2 = this.a;
                            commentStatusViewHolder2.u2(commentStatusViewHolder2.itemView, commentStatusViewHolder2.n);
                        }
                    }
                    this.a.l = i16;
                }
            });
        }
    }
}
