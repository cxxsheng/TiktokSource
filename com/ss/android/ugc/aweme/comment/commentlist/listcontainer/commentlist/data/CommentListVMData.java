package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data;

import X.AbstractC1045160dCB;
import X.C012S;
import X.C1037970d0a;
import X.C1042140d7J;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1045080dC3;
import X.C1045200dCF;
import X.C1045260dCL;
import X.C1045560dCp;
import X.C1046050dDc;
import X.C1046630dEY;
import X.C1047690dGG;
import X.C1048340dHJ;
import X.C1052020dNF;
import X.C20224513y4;
import X.C842030Wtq;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentControlInfo;
import com.ss.android.ugc.aweme.comment.model.CommentControlTipsModel;
import com.ss.android.ugc.aweme.comment.model.CommentFeedbackStruct;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentHintInfo;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoAbstractStruct;
import com.ss.android.ugc.aweme.comment.model.ImageChallengeCommentModel;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.model.TranslateConfig;
import com.ss.android.ugc.aweme.comment.param.SlidesDetailCommentParams;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.settings.CommentImageChallengeVHExitSetting;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.SurveyViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.ImageChallengeStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS119S1000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class CommentListVMData {
    public boolean LIZIZ;
    public boolean LIZLLL;
    public int LJFF;
    public Comment LJI;
    public int LJII;
    public VideoCommentPageParam LJIIIIZZ;
    public C1048340dHJ LJIIIZ;
    public String LJIIJ;
    public SurveyViewModel LJIIJJI;
    public C1046630dEY LJIIL;
    public TranslateConfig LJIILJJIL;
    public C1043750d9u LJIILL;
    public LifecycleOwner LJIILLIIL;
    public C1047690dGG LJIIZILJ;
    public FragmentActivity LJIJ;
    public SurveyInfo LJIJI;
    public CommentControlInfo LJIJJ;
    public CommentHintInfo LJIJJLI;
    public CommentGuideInfo LJIL;
    public Fragment LJJI;
    public final AbstractC1045160dCB LJJIIJ;
    public final Random LJJIIJZLJL;
    public final List<CommentReplyButtonStruct> LIZ = new ArrayList();
    public boolean LIZJ = true;
    public String LJ = "";
    public final List<Comment> LJIILIIL = new ArrayList();
    public final Lazy LJJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 290));
    public final Lazy LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 289));
    public final Lazy LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 291));
    public final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(74));

    public final FragmentActivity LJ() {
        FragmentActivity fragmentActivity = this.LJIJ;
        if (fragmentActivity == null) {
            C1047690dGG c1047690dGG = this.LJIIZILJ;
            if (c1047690dGG != null) {
                fragmentActivity = c1047690dGG.b;
            } else {
                fragmentActivity = null;
            }
            Intrinsics.checkNotNull(fragmentActivity);
        }
        return fragmentActivity;
    }

    @Deprecated(message = "后续会移除，如果要使用，请用相关的Ability")
    public final CommentViewDelegate LJI() {
        C1043750d9u c1043750d9u = this.LJIILL;
        if (c1043750d9u != null) {
            return c1043750d9u.F;
        }
        return null;
    }

    public final CommentRoot<?> LJFF() {
        CommentRoot<?> commentRootLJII = this.LJJIIJ.LJII();
        if (commentRootLJII == null) {
            C1047690dGG c1047690dGG = this.LJIIZILJ;
            if (c1047690dGG != null) {
                return c1047690dGG.d;
            }
            return null;
        }
        return commentRootLJII;
    }

    public final VideoCommentPageParam LJII() {
        MutableLiveData<VideoCommentPageParam> mutableLiveData;
        VideoCommentPageParam videoCommentPageParam = this.LJIIIIZZ;
        if (videoCommentPageParam == null) {
            C1043750d9u c1043750d9u = this.LJIILL;
            if (c1043750d9u != null && (mutableLiveData = c1043750d9u.b) != null) {
                return mutableLiveData.getValue();
            }
            return null;
        }
        return videoCommentPageParam;
    }

    public CommentListVMData() {
        AbstractC1045160dCB abstractC1045160dCB;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        do {
            arrayList.add(Character.valueOf(RangesKt___RangesKt.random(AbstractC1045160dCB.g, kotlin.random.Random.Default)));
            i++;
        } while (i < 4);
        sb.append(StringsKt__StringsJVMKt.replace$default(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null), ", ", "", false, 4, (Object) null));
        sb.append('_');
        long j = AbstractC1045160dCB.h;
        AbstractC1045160dCB.h = 1 + j;
        sb.append(j);
        String sessionId = sb.toString();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ALambdaS119S1000000_24 aLambdaS119S1000000_24 = new ALambdaS119S1000000_24(sessionId, 0);
        ConcurrentHashMap<String, WeakReference<AbstractC1045160dCB>> concurrentHashMap = C1045260dCL.LIZ;
        WeakReference<AbstractC1045160dCB> weakReference = concurrentHashMap.get(sessionId);
        if (weakReference == null || (abstractC1045160dCB = weakReference.get()) == null) {
            abstractC1045160dCB = (AbstractC1045160dCB) aLambdaS119S1000000_24.invoke();
            concurrentHashMap.put(sessionId, new WeakReference<>(abstractC1045160dCB));
        }
        Iterator<Map.Entry<String, WeakReference<AbstractC1045160dCB>>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().get() == null) {
                it.remove();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCommentSession size:");
        sb2.append(C1045260dCL.LIZ.size());
        ALog.d("RF_CommentSessionManager", StringBuilderCache.release(sb2));
        this.LJJIIJ = abstractC1045160dCB;
        this.LJJIIJZLJL = new Random();
    }

    public final String LJIIIIZZ(Comment parentComment) {
        Intrinsics.checkNotNullParameter(parentComment, "parentComment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parentComment.getCid());
        sb.append('_');
        sb.append(this.LJJIIJZLJL.nextInt());
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ(Comment comment) {
        String cid;
        String str = this.LJ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (TextUtils.equals(str, cid)) {
            this.LJI = comment;
            if (this.LJII == 4 && !TextUtils.isEmpty(this.LJIIJ) && comment != null) {
                comment.setLabelType(this.LJII);
                comment.setLabelText(this.LJIIJ);
            }
        }
    }

    public final void LIZIZ(List result, CommentItemList commentItemList) {
        Integer numLJJZZIII;
        Integer numLJJZZIII2;
        int iIntValue;
        Integer numLJJZZIII3;
        Intrinsics.checkNotNullParameter(result, "result");
        C1043750d9u c1043750d9u = this.LJIILL;
        int iIntValue2 = 0;
        if (c1043750d9u != null) {
            if (commentItemList != null && (numLJJZZIII3 = commentItemList.LJJZZIII()) != null) {
                iIntValue = numLJJZZIII3.intValue();
            } else {
                iIntValue = 0;
            }
            c1043750d9u.H0 = iIntValue;
        }
        if (commentItemList != null && (numLJJZZIII = commentItemList.LJJZZIII()) != null && numLJJZZIII.intValue() > 0) {
            ArrayList arrayList = (ArrayList) result;
            int size = arrayList.size();
            CommentFoldTipsStruct commentFoldTipsStruct = new CommentFoldTipsStruct();
            if (commentItemList != null && (numLJJZZIII2 = commentItemList.LJJZZIII()) != null) {
                iIntValue2 = numLJJZZIII2.intValue();
            }
            commentFoldTipsStruct.setFoldedCommentCount(iIntValue2);
            commentFoldTipsStruct.setCommentFoldTipsStatus(0);
            arrayList.add(size, commentFoldTipsStruct);
            C1043750d9u c1043750d9u2 = this.LJIILL;
            if (c1043750d9u2 != null) {
                c1043750d9u2.Z = 0;
                MutableLiveData<C1043270d98> mutableLiveData = c1043750d9u2.d;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(new C1043270d98(CommentListStatus.IDLE));
                }
            }
        }
    }

    public final void LIZ(CommentItemList commentItemList, List list) {
        String eventType;
        String hintCids;
        SurveyInfo surveyInfoLIZIZ;
        Integer surveyIndex;
        int iIntValue;
        int iIntValue2;
        Integer surveyIndex2;
        VideoCommentPageParam value;
        Long stayDuration;
        long jLongValue;
        SlidesDetailCommentParams slidesDetailCommentParams;
        FeedCommentConfigStruct feedCommentConfigStruct;
        ImageChallengeStruct imageChallengeStruct;
        String str;
        Object next;
        String hintCids2;
        List<String> listSplit;
        String[] strArr;
        TranslateConfig translateConfigLJLLL;
        C1043750d9u c1043750d9u;
        Intrinsics.checkNotNullParameter(list, "list");
        CommentRoot<?> commentRootLJFF = LJFF();
        int i = 0;
        if (commentRootLJFF != null && !C1042140d7J.LIZ(commentRootLJFF)) {
            return;
        }
        if (!C1045080dC3.LIZ(this.LJIJ) && (c1043750d9u = this.LJIILL) != null) {
            C1046050dDc.LIZIZ(list, c1043750d9u, LJII());
        }
        CommentRoot<?> commentRootLJFF2 = LJFF();
        VideoCommentPageParam videoCommentPageParamLJII = LJII();
        Aweme awemeLIZIZ = null;
        if (videoCommentPageParamLJII != null) {
            eventType = videoCommentPageParamLJII.getEventType();
        } else {
            eventType = null;
        }
        if (C1046050dDc.LJ(commentRootLJFF2, eventType)) {
            C1046050dDc.LIZ(list, LJFF(), LJII());
        }
        if (commentItemList != null && (translateConfigLJLLL = commentItemList.LJLLL()) != null) {
            this.LJIILJJIL = translateConfigLJLLL;
        }
        LIZJ(list, commentItemList, false);
        LIZIZ(list, commentItemList);
        CommentRoot<?> commentRootLJFF3 = LJFF();
        if (commentRootLJFF3 != null && C1052020dNF.LJIILJJIL(commentRootLJFF3) && C1037970d0a.LIZ(LJII())) {
            ((ArrayList) list).add(0, new CommentVideoAbstractStruct(LJFF()));
        }
        VideoCommentPageParam videoCommentPageParamLJII2 = LJII();
        if (videoCommentPageParamLJII2 != null) {
            hintCids = videoCommentPageParamLJII2.getHintCids();
        } else {
            hintCids = null;
        }
        if (!TextUtils.isEmpty(hintCids)) {
            VideoCommentPageParam videoCommentPageParamLJII3 = LJII();
            if (videoCommentPageParamLJII3 != null && (hintCids2 = videoCommentPageParamLJII3.getHintCids()) != null && (listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(hintCids2, 0)) != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null) {
                str = strArr[0];
            } else {
                str = null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(str, C1043910dAA.LIZ((ICommentItem) next))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ICommentItem iCommentItem = (ICommentItem) next;
            if (iCommentItem instanceof CommentItemViewState) {
                ((CommentItemViewState) iCommentItem).LJJIL(true);
            }
        }
        C842030Wtq c842030Wtq = C842030Wtq.LIZ;
        CommentRoot<?> commentRootLJFF4 = LJFF();
        boolean zDl1 = ((CommentOrientationViewModel) this.LJJ.getValue()).dl1();
        c842030Wtq.getClass();
        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJFF4);
        if (awemeLIZIZ2 != null && (feedCommentConfigStruct = awemeLIZIZ2.feedCommentConfig) != null && (imageChallengeStruct = feedCommentConfigStruct.imageChallenge) != null && StringUtilsKt.isNonNullOrEmpty(imageChallengeStruct.insertText) && StringUtilsKt.isNonNullOrEmpty(imageChallengeStruct.insertButtonText) && imageChallengeStruct.insertIndex > 0 && CommentControlUtil.LIZ(commentRootLJFF4) && CommentControlUtil.LJ(commentRootLJFF4) && !zDl1) {
            AhaUtil.Companion.getClass();
            if (!DateUtils.isSameDay(C842030Wtq.LIZIZ().getLong("key_insert_vh_last_close_time", -1L)) && C842030Wtq.LIZIZ().getInt("key_insert_vh_consecutive_days", 0) < ((Number) CommentImageChallengeVHExitSetting.LIZ.getValue()).intValue()) {
                int i2 = imageChallengeStruct.insertIndex;
                int i3 = 0;
                int i4 = 0;
                int i5 = -1;
                for (Object obj : list) {
                    int i6 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ICommentItem iCommentItem2 = (ICommentItem) obj;
                    if ((iCommentItem2.getViewType() == 1 || iCommentItem2.getViewType() == 0) && (i4 = i4 + 1) == i2) {
                        i5 = i3;
                    }
                    i3 = i6;
                }
                if (i5 >= 0) {
                    if (commentRootLJFF4 != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF4);
                    }
                    ((ArrayList) list).add(i5, new ImageChallengeCommentModel(awemeLIZIZ));
                    return;
                } else if (i4 == i2) {
                    ArrayList arrayList = (ArrayList) list;
                    int size = arrayList.size();
                    if (commentRootLJFF4 != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF4);
                    }
                    arrayList.add(size, new ImageChallengeCommentModel(awemeLIZIZ));
                    return;
                }
            }
        }
        SurveyViewModel surveyViewModel = this.LJIIJJI;
        if (surveyViewModel != null) {
            CommentRoot<?> commentRootLJFF5 = LJFF();
            SurveyInfo surveyInfoLIZIZ2 = surveyViewModel.LIZJ.LIZIZ();
            if (surveyInfoLIZIZ2 != null && surveyViewModel.LIZ(commentRootLJFF5) && (((value = surveyViewModel.LJII.b.getValue()) == null || (slidesDetailCommentParams = value.getSlidesDetailCommentParams()) == null || !slidesDetailCommentParams.isSlidesDetail()) && (stayDuration = surveyInfoLIZIZ2.getStayDuration()) != null && stayDuration.longValue() > 0)) {
                Long stayDuration2 = surveyInfoLIZIZ2.getStayDuration();
                if (stayDuration2 != null) {
                    jLongValue = stayDuration2.longValue();
                } else {
                    jLongValue = 0;
                }
                surveyViewModel.LIZJ(commentRootLJFF5, jLongValue);
                surveyViewModel.LJIIIIZZ = true;
            }
        }
        SurveyViewModel surveyViewModel2 = this.LJIIJJI;
        if (surveyViewModel2 == null) {
            return;
        }
        CommentRoot<?> commentRootLJFF6 = LJFF();
        if (!surveyViewModel2.LIZ(commentRootLJFF6) || (surveyInfoLIZIZ = surveyViewModel2.LIZJ.LIZIZ()) == null) {
            return;
        }
        Long stayDuration3 = surveyInfoLIZIZ.getStayDuration();
        if ((stayDuration3 != null && stayDuration3.longValue() > 0) || (surveyIndex = surveyInfoLIZIZ.getSurveyIndex()) == null || (iIntValue = surveyIndex.intValue()) < 0 || ((ArrayList) list).size() < iIntValue) {
            return;
        }
        SurveyInfo surveyInfoLIZIZ3 = surveyViewModel2.LIZJ.LIZIZ();
        if (surveyInfoLIZIZ3 != null && (surveyIndex2 = surveyInfoLIZIZ3.getSurveyIndex()) != null) {
            iIntValue2 = surveyIndex2.intValue();
        } else {
            iIntValue2 = -1;
        }
        int i7 = -1;
        int i8 = 0;
        for (Object obj2 : list) {
            int i9 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ICommentItem iCommentItem3 = (ICommentItem) obj2;
            if (iCommentItem3.getViewType() == 1 || iCommentItem3.getViewType() == 0) {
                int i10 = i8 + 1;
                if (i8 != iIntValue2) {
                    i = i7;
                }
                i7 = i;
                i8 = i10;
            }
            i = i9;
        }
        if (i7 >= 0) {
            int i11 = i7 - 1;
            if (C1045560dCp.LIZ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(list, i11))) {
                ((ArrayList) list).remove(i11);
                i7 = i11;
            }
            if (CommentFeatureSettingsForPublishTips.LIZ() && C1045560dCp.LIZJ((ICommentItem) CollectionsKt___CollectionsKt.getOrNull(list, i7))) {
                i7++;
            }
            if (commentRootLJFF6 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF6);
            }
            ((ArrayList) list).add(i7, new CommentFeedbackStruct(awemeLIZIZ, surveyInfoLIZIZ3, true));
            return;
        }
        if (i8 != iIntValue2) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) list;
        int size2 = arrayList2.size();
        if (commentRootLJFF6 != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF6);
        }
        arrayList2.add(size2, new CommentFeedbackStruct(awemeLIZIZ, surveyInfoLIZIZ3, true));
    }

    public final void LIZJ(List<ICommentItem> result, CommentItemList commentItemList, boolean z) {
        VideoCommentPageParam videoCommentPageParamLJII;
        Intrinsics.checkNotNullParameter(result, "result");
        if (commentItemList == null || commentItemList.LJJZZI() == null || ((videoCommentPageParamLJII = LJII()) != null && videoCommentPageParamLJII.isSlidesDetail())) {
            this.LJIJJ = null;
            return;
        }
        if (z) {
            ArrayList arrayList = (ArrayList) result;
            arrayList.add(arrayList.size(), new CommentControlTipsModel(commentItemList.LJJZZI()));
        } else {
            ((ArrayList) result).add(0, new CommentControlTipsModel(commentItemList.LJJZZI()));
        }
        this.LJIJJ = commentItemList.LJJZZI();
    }

    public final void LIZLLL(C1045200dCF commentNode, List<ICommentItem> list, boolean z) {
        ICommentItem next;
        ICommentItem next2;
        String eventType;
        CommentItemViewState commentItemViewState;
        String replyToReplyId;
        CommentItemViewState commentItemViewState2;
        CommentItemViewState commentItemViewState3;
        Comment comment;
        CommentItemViewState commentItemViewState4;
        int i;
        CommentItemViewState commentItemViewState5;
        Intrinsics.checkNotNullParameter(commentNode, "commentNode");
        Intrinsics.checkNotNullParameter(list, "list");
        if (z) {
            ArrayList arrayList = (ArrayList) list;
            arrayList.add(new CommentItemViewState(1, commentNode.LIZ));
            Iterator<T> it = commentNode.LIZIZ.iterator();
            while (it.hasNext()) {
                C20224513y4.LIZ(new CommentItemViewState(2, (Comment) it.next()), list);
            }
            Iterator<ICommentItem> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next.getViewType() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ICommentItem iCommentItem = next;
            String cid = C1043910dAA.LIZ(iCommentItem);
            Intrinsics.checkNotNullParameter(cid, "cid");
            C1048340dHJ c1048340dHJ = this.LJIIIZ;
            if (c1048340dHJ != null && (((i = c1048340dHJ.c) == 1 || i == 0) && Intrinsics.areEqual(this.LJ, cid))) {
                if ((iCommentItem instanceof CommentItemViewState) && (commentItemViewState5 = (CommentItemViewState) iCommentItem) != null) {
                    commentItemViewState5.LJJIL(true);
                }
            } else {
                Iterator<ICommentItem> it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        ICommentItem iCommentItem2 = next2;
                        if (iCommentItem2.getViewType() == 2 && TextUtils.equals(this.LJ, C1043910dAA.LIZ(iCommentItem2))) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                ICommentItem iCommentItem3 = next2;
                if (iCommentItem3 != null) {
                    VideoCommentPageParam videoCommentPageParamLJII = LJII();
                    if (videoCommentPageParamLJII == null || (eventType = videoCommentPageParamLJII.getEventType()) == null) {
                        eventType = "";
                    }
                    if (TextUtils.equals(eventType, "message")) {
                        int size = list.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                int i2 = size - 1;
                                if (((ICommentItem) arrayList.get(size)).getViewType() == 2 && TextUtils.equals(C1043910dAA.LIZ((ICommentItem) arrayList.get(size)), this.LJ)) {
                                    Object obj = arrayList.get(size);
                                    if ((obj instanceof CommentItemViewState) && (commentItemViewState4 = (CommentItemViewState) obj) != null) {
                                        commentItemViewState4.LJJIL(true);
                                    }
                                    while (size > 0) {
                                        Object obj2 = arrayList.get(size);
                                        if ((obj2 instanceof CommentItemViewState) && (commentItemViewState3 = (CommentItemViewState) obj2) != null && (comment = commentItemViewState3.getComment()) != null) {
                                            replyToReplyId = comment.getReplyToReplyId();
                                        } else {
                                            replyToReplyId = null;
                                        }
                                        size--;
                                        if (!TextUtils.equals(replyToReplyId, C1043910dAA.LIZ((ICommentItem) arrayList.get(size)))) {
                                            break;
                                        }
                                        Object obj3 = arrayList.get(size);
                                        if ((obj3 instanceof CommentItemViewState) && (commentItemViewState2 = (CommentItemViewState) obj3) != null) {
                                            commentItemViewState2.LJJIL(true);
                                        }
                                    }
                                } else if (i2 < 0) {
                                    break;
                                } else {
                                    size = i2;
                                }
                            }
                        }
                    } else if ((iCommentItem3 instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) iCommentItem3) != null) {
                        commentItemViewState.LJJIL(true);
                    }
                }
            }
        } else {
            ((ArrayList) list).add(new CommentItemViewState(commentNode.LIZ));
            Iterator<T> it4 = commentNode.LIZIZ.iterator();
            while (it4.hasNext()) {
                C20224513y4.LIZ(new CommentItemViewState((Comment) it4.next()), list);
            }
        }
        if (commentNode.LIZ.getReplyCommentTotal() - commentNode.LIZIZ.size() > 0) {
            Comment comment2 = commentNode.LIZ;
            CommentReplyButtonStruct commentReplyButtonStruct = new CommentReplyButtonStruct(-1, comment2, LJIIIIZZ(comment2));
            commentReplyButtonStruct.LJJI(commentNode.LIZ.getSortLogId());
            if (C012S.LIZ == 1) {
                ((ArrayList) this.LIZ).add(commentReplyButtonStruct);
            }
            ((ArrayList) list).add(commentReplyButtonStruct);
        }
    }
}
