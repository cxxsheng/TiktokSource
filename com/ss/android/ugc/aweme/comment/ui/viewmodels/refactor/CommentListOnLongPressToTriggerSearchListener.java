package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C1037980d0b;
import X.C1038580d1Z;
import X.C1042300d7Z;
import X.C1043750d9u;
import X.C1050760dLD;
import X.C1052020dNF;
import X.C1060910dba;
import X.C1062810dee;
import X.C508590JqI;
import X.InterfaceC1039710d3O;
import X.InterfaceC1039760d3T;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.services.ICommentLongPressItemDelegate;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListOnLongPressToTriggerSearchListener implements InterfaceC1039760d3T, InterfaceC1039710d3O {
    public final FragmentActivity a;
    public final Fragment b;
    public final C1043750d9u c;
    public CommentRoot<?> d;
    public VideoCommentPageParam e;
    public final Lazy f;

    @Override // X.InterfaceC1039710d3O
    public final void LJIILLIIL(CommentReplyButtonStruct commentReplyButtonStruct, C1042300d7Z c1042300d7Z) {
    }

    public final VideoCommentPageParam LJJIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.e;
        if (videoCommentPageParam == null) {
            return this.c.b.getValue();
        }
        return videoCommentPageParam;
    }

    @Override // X.InterfaceC1039760d3T
    public final void LJIIIIZZ(Comment comment) {
        String eventType;
        String eventType2;
        String enterFrom;
        String groupId;
        String enterFrom2;
        String groupId2;
        Map<String, Object> extra;
        Map<String, Object> extra2;
        Map<String, Object> extra3;
        boolean z;
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentActionParams commentActionParams = new CommentActionParams(this.a);
        commentActionParams.LJIIJ = BtmSDK.INSTANCE.getPageId(PageFinder.via(this.b));
        commentActionParams.LJI = this.d;
        commentActionParams.LJIIIIZZ = comment;
        C1043750d9u c1043750d9u = this.c;
        String cid = comment.getCid();
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.a;
        }
        boolean z2 = c1043750d9u.Yk1(lifecycleOwner, cid) instanceof CommentItemViewState;
        commentActionParams.LJII = this.b;
        VideoCommentPageParam videoCommentPageParamLJJIIZ = LJJIIZ();
        CommentRoot<?> commentRoot = this.d;
        boolean zIsLandscape = false;
        boolean z3 = true;
        if (commentRoot != null && C1052020dNF.LJIILLIIL(commentRoot) && videoCommentPageParamLJJIIZ != null && (extra3 = videoCommentPageParamLJJIIZ.getExtra()) != null) {
            CommentRoot<?> commentRoot2 = this.d;
            if (commentRoot2 != null) {
                z = commentRoot2.LIZJ instanceof HotSpotCardGroupData;
            } else {
                z = false;
            }
            extra3.put("trending_cmt_card_level", C1062810dee.LIZJ(comment, z));
        }
        VideoCommentPageParam videoCommentPageParamLJJIIZ2 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ2 != null) {
            eventType = videoCommentPageParamLJJIIZ2.getEventType();
        } else {
            eventType = null;
        }
        if (TextUtils.equals(eventType, "comment_board")) {
            if (videoCommentPageParamLJJIIZ != null && (extra2 = videoCommentPageParamLJJIIZ.getExtra()) != null) {
                extra2.put("is_pic_inflow", ProfileManager.VERSION);
            }
            if (C1038580d1Z.LIZIZ() && videoCommentPageParamLJJIIZ != null && (extra = videoCommentPageParamLJJIIZ.getExtra()) != null) {
                extra.put("inflow_icon_position", "bottom");
            }
        }
        commentActionParams.LJIIL = videoCommentPageParamLJJIIZ;
        if (!((CommentOrientationViewModel) this.f.getValue()).dl1() && !((CommentOrientationViewModel) this.f.getValue()).e) {
            z3 = false;
        }
        commentActionParams.LJIIJJI = z3;
        VideoCommentPageParam videoCommentPageParamLJJIIZ3 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ3 == null || (eventType2 = videoCommentPageParamLJJIIZ3.getEventType()) == null) {
            eventType2 = "";
        }
        commentActionParams.LJIIIZ = eventType2;
        commentActionParams.LJIILIIL = false;
        VideoCommentPageParam videoCommentPageParamLJJIIZ4 = LJJIIZ();
        if (videoCommentPageParamLJJIIZ4 != null) {
            zIsLandscape = videoCommentPageParamLJJIIZ4.isLandscape();
        }
        if (C1050760dLD.LIZ(comment, zIsLandscape)) {
            ICommentLongPressItemDelegate.LIZ.getClass();
            Set services = ServiceManager.get().getServices(ICommentLongPressItemDelegate.class);
            if (services != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : services) {
                    if (((ICommentLongPressItemDelegate) obj).LIZIZ(commentActionParams)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ICommentLongPressItemDelegate iCommentLongPressItemDelegate = (ICommentLongPressItemDelegate) it.next();
                    FragmentActivity fragmentActivity = this.a;
                    VideoCommentPageParam videoCommentPageParamLJJIIZ5 = LJJIIZ();
                    if (videoCommentPageParamLJJIIZ5 != null) {
                        enterFrom2 = videoCommentPageParamLJJIIZ5.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    VideoCommentPageParam videoCommentPageParamLJJIIZ6 = LJJIIZ();
                    if (videoCommentPageParamLJJIIZ6 != null) {
                        groupId2 = videoCommentPageParamLJJIIZ6.getGroupId();
                    } else {
                        groupId2 = null;
                    }
                    iCommentLongPressItemDelegate.LIZLLL(new C1060910dba(fragmentActivity, comment, enterFrom2, groupId2, commentActionParams, null));
                }
                return;
            }
            return;
        }
        ICommentLongPressItemDelegate.LIZ.getClass();
        Set services2 = ServiceManager.get().getServices(ICommentLongPressItemDelegate.class);
        if (services2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : services2) {
                if (((ICommentLongPressItemDelegate) obj2).LIZIZ(commentActionParams)) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ICommentLongPressItemDelegate iCommentLongPressItemDelegate2 = (ICommentLongPressItemDelegate) it2.next();
                FragmentActivity fragmentActivity2 = this.a;
                VideoCommentPageParam videoCommentPageParamLJJIIZ7 = LJJIIZ();
                if (videoCommentPageParamLJJIIZ7 != null) {
                    enterFrom = videoCommentPageParamLJJIIZ7.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                VideoCommentPageParam videoCommentPageParamLJJIIZ8 = LJJIIZ();
                if (videoCommentPageParamLJJIIZ8 != null) {
                    groupId = videoCommentPageParamLJJIIZ8.getGroupId();
                } else {
                    groupId = null;
                }
                iCommentLongPressItemDelegate2.LIZLLL(new C1060910dba(fragmentActivity2, comment, enterFrom, groupId, commentActionParams, new ALambdaS497S0200000_24(iCommentLongPressItemDelegate2, commentActionParams, 63)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentListOnLongPressToTriggerSearchListener(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.c = c1043750d9uLIZIZ;
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 393));
        activity = fragment != 0 ? fragment : activity;
        c1043750d9uLIZIZ.a.observe(activity, new C508590JqI(new ALambdaS908S0100000_24(this, 302)));
        c1043750d9uLIZIZ.b.observe(activity, new C508590JqI(new ALambdaS908S0100000_24(this, 303)));
    }
}
