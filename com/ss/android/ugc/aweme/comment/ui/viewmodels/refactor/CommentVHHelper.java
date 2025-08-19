package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.AbstractC1044100dAT;
import X.C0O3W;
import X.C1036740cyb;
import X.C1037980d0b;
import X.C1039590d3C;
import X.C1040620d4r;
import X.C1041290d5w;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1041880d6t;
import X.C1042140d7J;
import X.C1043210d92;
import X.C1043750d9u;
import X.C1044110dAU;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045080dC3;
import X.C1046690dEe;
import X.C1046700dEf;
import X.C1046720dEh;
import X.C1047160dFP;
import X.C1047170dFQ;
import X.C1048340dHJ;
import X.C1052020dNF;
import X.C1054320dQx;
import X.C1056400dUJ;
import X.C1066560dkh;
import X.C2304211F1c;
import X.C644350P9a;
import X.CallableC1046760dEl;
import X.InterfaceC1043310d9C;
import X.InterfaceC1044930dBo;
import X.InterfaceC1046730dEi;
import X.InterfaceC1046740dEj;
import X.InterfaceC1047300dFd;
import X.InterfaceC1047640dGB;
import X.InterfaceC1049520dJD;
import X.InterfaceC1051350dMA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.PostCommentMobUtil;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS200S1100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentVHHelper {
    public static final CommentVHHelper LIZ = new CommentVHHelper();

    @JvmStatic
    public static final void LIZIZ(Fragment fragment) {
        AbstractC1044100dAT abstractC1044100dAT;
        if (fragment != null && (abstractC1044100dAT = (AbstractC1044100dAT) C1056400dUJ.LIZIZ(C1044110dAU.class, fragment)) != null) {
            abstractC1044100dAT.LIZ(Boolean.TRUE);
        }
    }

    public static void LJFF(LifecycleOwner lifecycleOwner, String str, InterfaceC1049520dJD interfaceC1049520dJD) {
        InputContent inputContentNa;
        if (lifecycleOwner != null) {
            if (interfaceC1049520dJD != null && (inputContentNa = interfaceC1049520dJD.Na()) != null && inputContentNa.LIZIZ()) {
                CommentInputManagerExtKt.LJI(null, true, false, "image_feed_publish_click", interfaceC1049520dJD, new ALambdaS200S1100000_24(lifecycleOwner, str, 4));
                return;
            }
            InterfaceC1047640dGB interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, lifecycleOwner);
            if (interfaceC1047640dGB == null) {
                return;
            }
            interfaceC1047640dGB.DL0(str, null);
        }
    }

    @JvmStatic
    public static final void LIZJ(FragmentActivity activity, C1043750d9u commentListVM, Comment comment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
        Intrinsics.checkNotNullParameter(comment, "comment");
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJJIJIL(activity, new AudioCommentPlayStateModel(2, null, null));
        C644350P9a c644350P9a = commentListVM.H;
        if (c644350P9a != null) {
            List listLIZ = c644350P9a.LIZ(InterfaceC1046740dEj.class);
            if (listLIZ != null && !listLIZ.isEmpty()) {
                Iterator it = listLIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1046740dEj) it.next()).LJJ(comment);
                }
                return;
            }
            return;
        }
        commentListVM.h.setValue(comment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJ(Comment comment, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot, Map<String, Long> timeSet, C1036740cyb c1036740cyb) {
        long jLongValue;
        String cid;
        String strYk1;
        String eventType;
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        String str5;
        Long lValueOf;
        String uid;
        InterfaceC1051350dMA commentTrackNode;
        Long duration;
        User userLIZIZ;
        String uid2;
        Long l;
        Intrinsics.checkNotNullParameter(timeSet, "timeSet");
        if (comment == null) {
            return;
        }
        if (StringUtilsKt.isNonNullOrEmpty(comment.getCid()) && (l = timeSet.get(comment.getCid())) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        if (jLongValue != 0 && jCurrentTimeMillis > 30) {
            String strLJIILIIL = C1042140d7J.LJIILIIL(comment);
            String str6 = "";
            if (!C1042140d7J.LJIJJLI(comment)) {
                cid = "";
            } else {
                cid = comment.getCid();
            }
            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
            if (c1048340dHJLIZ != null) {
                strYk1 = c1048340dHJLIZ.Yk1();
            } else {
                strYk1 = null;
            }
            C1046720dEh c1046720dEhLIZ = C1041880d6t.LIZ(comment);
            C1046690dEe c1046690dEe = new C1046690dEe();
            c1046690dEe.LJJJZ = comment.getCid();
            if (videoCommentPageParam == null || (eventType = videoCommentPageParam.getEventType()) == null) {
                eventType = "";
            }
            c1046690dEe.LIZ = eventType;
            c1046690dEe.LJJLIIIJ = C1039590d3C.LIZ(comment);
            boolean zLJ = false;
            if (commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot)) {
                str = "";
            } else {
                str = commentRoot.LIZ;
            }
            c1046690dEe.LIZIZ = str;
            c1046690dEe.LJFF = strLJIILIIL;
            c1046690dEe.LJ = C1042140d7J.LJIIL(comment);
            c1046690dEe.LJII = cid;
            c1046690dEe.LJIIIZ = jCurrentTimeMillis;
            User user = comment.getUser();
            if (user != null && (uid2 = user.getUid()) != null) {
                str6 = uid2;
            }
            c1046690dEe.LJIILL = str6;
            c1046690dEe.LJIJI = C1044620dBJ.LJIIJ(comment);
            c1046690dEe.LJJIFFI = c1046720dEhLIZ.LIZ;
            c1046690dEe.LJJII = c1046720dEhLIZ.LIZIZ;
            c1046690dEe.LJJIII = c1046720dEhLIZ.LIZJ;
            c1046690dEe.LJJIIJ = c1046720dEhLIZ.LIZLLL;
            c1046690dEe.LJJIIJZLJL = c1046720dEhLIZ.LJ;
            c1046690dEe.LJJIIZ = c1046720dEhLIZ.LJFF;
            c1046690dEe.LJJIIZI = c1046720dEhLIZ.LJI;
            c1046690dEe.LJJIJ = c1046720dEhLIZ.LJII;
            c1046690dEe.LJJIJIIJI = C1044620dBJ.LJJIJIL(comment) ? 1 : 0;
            if (c1036740cyb == null || (str2 = c1036740cyb.LJFF) == null) {
                str2 = "0";
            }
            c1046690dEe.LJJIJIIJIL = str2;
            if (c1036740cyb != null) {
                str3 = c1036740cyb.LIZLLL;
            } else {
                str3 = null;
            }
            c1046690dEe.LJJIL = str3;
            if (c1036740cyb != null) {
                num = c1036740cyb.LIZIZ;
            } else {
                num = null;
            }
            c1046690dEe.LJJIJL = num;
            if (c1036740cyb != null) {
                str4 = c1036740cyb.LIZ;
            } else {
                str4 = null;
            }
            c1046690dEe.LJJIJIL = str4;
            if (c1036740cyb != null) {
                str5 = c1036740cyb.LIZJ;
            } else {
                str5 = null;
            }
            c1046690dEe.LJJIJLIJ = str5;
            if (c1036740cyb != null) {
                lValueOf = Long.valueOf(c1036740cyb.LJ);
            } else {
                lValueOf = null;
            }
            c1046690dEe.LJJIZ = lValueOf;
            Integer numLJIILIIL = C1044620dBJ.LJIILIIL(comment);
            if (numLJIILIIL != null) {
                c1046690dEe.LJJJJL = numLJIILIIL;
            }
            if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            c1046690dEe.LJJJJJ = uid;
            if (commentRoot != null) {
                zLJ = commentRoot.LJ();
            }
            c1046690dEe.LJJJJJL = zLJ;
            c1046690dEe.LJJJJI = true;
            c1046690dEe.LJJJJLL = strYk1;
            c1046690dEe.LIZJ = comment.getSortTags();
            c1046690dEe.LIZLLL = comment.getParentSortTags();
            if (videoCommentPageParam != null) {
                commentTrackNode = videoCommentPageParam.getCommentTrackNode();
            } else {
                commentTrackNode = null;
            }
            c1046690dEe.LJJLIIIJJI = commentTrackNode;
            CommentAudioStruct commentAudio = comment.getCommentAudio();
            if (commentAudio != null) {
                duration = commentAudio.getDuration();
            } else {
                duration = null;
            }
            c1046690dEe.LJJL = duration;
            C1046700dEf c1046700dEf = new C1046700dEf(c1046690dEe);
            for (Map.Entry entry : ((LinkedHashMap) C1040620d4r.LIZ(comment.getCid(), true)).entrySet()) {
                c1046700dEf.LIZ.put(entry.getKey(), entry.getValue());
            }
            Task.call(new CallableC1046760dEl(c1046700dEf), MobClickHelper.getExecutorService());
            String cid2 = comment.getCid();
            if (cid2 != null) {
                timeSet.put(cid2, 0L);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(String action, String str, CommentRoot<?> commentRoot, Comment comment, boolean z, InterfaceC1051350dMA interfaceC1051350dMA) {
        Intrinsics.checkNotNullParameter(action, "action");
        C1041840d6p.LIZ(new C1041850d6q(action, str, commentRoot, comment, z, 96), interfaceC1051350dMA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZLLL(Comment comment, Fragment fragment, FragmentActivity activity, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot, InterfaceC1046730dEi interfaceC1046730dEi) {
        int i;
        int i2;
        String aid;
        String eventType;
        String groupId;
        String cid;
        C1043750d9u c1043750d9uLIZIZ;
        InterfaceC1044930dBo interfaceC1044930dBoLIZ;
        List<Comment> listFc0;
        InterfaceC1047300dFd interfaceC1047300dFd;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (comment == null) {
            return;
        }
        String text = comment.getText();
        PublishMobParam publishMobParam = new PublishMobParam();
        publishMobParam.LJIJI = text;
        C1047170dFQ c1047170dFQ = (C1047170dFQ) ((HashMap) C1047160dFP.LIZJ).get(comment.getFakeId());
        int iIntValue = -1;
        if (c1047170dFQ != null) {
            i = c1047170dFQ.LJ;
        } else {
            i = -1;
        }
        publishMobParam.LJIIIZ = i;
        publishMobParam.LJIIZILJ = EmojiViewHelper.LJIIJ(text);
        List<TextExtraStruct> textExtra = comment.getTextExtra();
        if (textExtra != null) {
            if ((textExtra instanceof Collection) && textExtra.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it = textExtra.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 0 && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            i2 = -1;
        }
        publishMobParam.LJIJ = i2;
        CommentRoot<?> commentRoot2 = publishMobParam.LJFF;
        Integer numValueOf = null;
        if (commentRoot2 == null || (aid = commentRoot2.LIZ) == null) {
            Aweme awemeLIZIZ = publishMobParam.LIZIZ();
            if (awemeLIZIZ != null) {
                aid = awemeLIZIZ.getAid();
            } else {
                aid = null;
            }
        }
        HashMap map = new HashMap();
        if (videoCommentPageParam != null) {
            eventType = videoCommentPageParam.getEventType();
        } else {
            eventType = null;
        }
        map.put("enter_from", eventType);
        C2304211F1c.LIZ("DUPLICATE_MOB_POST_COMMENT", aid, map);
        if (!C1045080dC3.LIZ(activity)) {
            if (fragment != null && (interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment)) != null) {
                interfaceC1047300dFd.da(C1047160dFP.LIZJ(comment), publishMobParam, true);
            }
        } else if (interfaceC1046730dEi != null) {
            interfaceC1046730dEi.da(C1047160dFP.LIZJ(comment), publishMobParam, true);
        }
        if (videoCommentPageParam != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        Comment comment2 = publishMobParam.LJI;
        if (comment2 != null) {
            cid = comment2.getCid();
        } else {
            cid = null;
        }
        PasteEditMethod pasteEditMethodLIZ = C1054320dQx.LIZ(activity, groupId, cid);
        Intrinsics.checkNotNullParameter(pasteEditMethodLIZ, "<set-?>");
        publishMobParam.LJLJL = pasteEditMethodLIZ;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        if (C1044770dBY.LIZ) {
            C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
            Fragment fragment2 = activity;
            if (fragment != null) {
                fragment2 = fragment;
            }
            c1043210d92.getClass();
            interfaceC1044930dBoLIZ = C1043210d92.LIZ(fragment2);
        } else {
            CommentViewDelegate commentViewDelegate = c1043750d9uLIZIZ.F;
            if (commentViewDelegate != null) {
                interfaceC1044930dBoLIZ = commentViewDelegate.d;
            } else {
                interfaceC1044930dBoLIZ = null;
            }
        }
        CommentVHHelper commentVHHelper = LIZ;
        Comment comment3 = publishMobParam.LJI;
        commentVHHelper.getClass();
        if (comment3 != null) {
            String strLJIIL = C1042140d7J.LJIIL(comment3);
            if (interfaceC1044930dBoLIZ != null && (listFc0 = interfaceC1044930dBoLIZ.Fc0()) != null) {
                Iterator<Comment> it2 = listFc0.iterator();
                int i3 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().getCid(), strLJIIL)) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i3);
                if (numValueOf2 != null && C1066560dkh.LIZ(numValueOf2, -1)) {
                    iIntValue = numValueOf2.intValue() + 1;
                }
            }
        }
        publishMobParam.LJLJLJ = iIntValue;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        PostCommentMobUtil.LJ(commentRoot, C1047160dFP.LIZJ(comment), publishMobParam);
        List<CommentImageStruct> imageList = comment.getImageList();
        if (imageList != null) {
            numValueOf = Integer.valueOf(imageList.size());
        }
        c1047160dFP.commentRetrySendMob(numValueOf);
        InterfaceC1049520dJD interfaceC1049520dJD = c1043750d9uLIZIZ.G;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.t(comment);
        }
        LIZ("cell_retry_tap", C0O3W.LIZIZ(fragment), commentRoot, comment, false, null);
    }
}
