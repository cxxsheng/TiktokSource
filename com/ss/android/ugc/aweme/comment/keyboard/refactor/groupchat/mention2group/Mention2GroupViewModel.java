package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import X.AbstractC1049740dJZ;
import X.AbstractC1058070dX0;
import X.C08TW;
import X.C1048990dIM;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1052020dNF;
import X.C1053070dOw;
import X.C1055690dTA;
import X.C1057430dVy;
import X.C1057440dVz;
import X.C1057450dW0;
import X.C1058780dY9;
import X.C1058790dYA;
import X.C1063050df2;
import X.InterfaceC1058400dXX;
import android.text.Editable;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupEnableEnterFromListSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupShareScoreRateThreShold;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes18.dex */
public final class Mention2GroupViewModel extends StateViewModel<C1063050df2> {
    public final C1055690dTA g;
    public final InterfaceC1058400dXX h;
    public final Map<String, User> i;
    public final Lazy j;
    public Job k;

    public final String ml1() {
        MentionHintHelper mentionHintHelperVR0;
        InterfaceC1058400dXX interfaceC1058400dXX = this.h;
        if (interfaceC1058400dXX != null && (mentionHintHelperVR0 = interfaceC1058400dXX.VR0()) != null) {
            return mentionHintHelperVR0.LJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049760dJb) {
            ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 220));
            return;
        }
        if (event instanceof C1049750dJa) {
            ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 220));
            return;
        }
        if (event instanceof C1058780dY9) {
            ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 221));
            return;
        }
        if (event instanceof C1057450dW0) {
            ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 221));
            return;
        }
        if (event instanceof C1057440dVz) {
            ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 221));
            return;
        }
        if (event instanceof C1058790dYA) {
            ll1(new ALambdaS908S0100000_24((AbstractC1058070dX0) event, 221));
            return;
        }
        if (!(event instanceof C1057430dVy)) {
            return;
        }
        Job job = this.k;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.k = null;
        ((LinkedHashMap) this.i).clear();
        ll1(new ALambdaS908S0100000_24(C1057430dVy.LIZ, 221));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mention2GroupViewModel(C1055690dTA inputContext, C1063050df2 initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.g = inputContext;
        InterfaceC1058400dXX.D1.getClass();
        this.h = C1048990dIM.LIZ(inputContext);
        this.i = new LinkedHashMap();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 320));
    }

    public final Set nl1(Boolean bool, String str) {
        Long longOrNull;
        Long longOrNull2;
        MentionEditText.MentionSpan[] mentionText;
        List listFilterNotNull;
        Long longOrNull3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            CommentMentionEditText commentMentionEditText = (CommentMentionEditText) this.j.getValue();
            if (commentMentionEditText != null && (mentionText = commentMentionEditText.getMentionText()) != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(mentionText)) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                Iterator it = listFilterNotNull.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MentionEditText.MentionSpan) it.next()).a);
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (str2 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                        linkedHashSet.add(Long.valueOf(longOrNull3.longValue()));
                    }
                }
            }
            Editable text = null;
            if (str != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            } else {
                longOrNull = null;
            }
            if (bool != null && longOrNull != null) {
                if (bool.booleanValue()) {
                    linkedHashSet.add(longOrNull);
                } else {
                    linkedHashSet.remove(longOrNull);
                }
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(curUserId)) != null) {
                linkedHashSet.remove(Long.valueOf(longOrNull2.longValue()));
            }
            StringBuilder sb = new StringBuilder();
            sb.append("zyh comment Mention2GroupViewModel.kt getMentionList 2 enter_from:");
            sb.append(this.g.q);
            sb.append(' ');
            CommentMentionEditText commentMentionEditText2 = (CommentMentionEditText) this.j.getValue();
            if (commentMentionEditText2 != null) {
                text = commentMentionEditText2.getText();
            }
            sb.append((Object) text);
            sb.append(" uid2");
            sb.append(linkedHashSet);
            sb.append("  isChecked");
            sb.append(bool);
            C1053070dOw.LIZIZ(sb.toString()).LIZLLL();
            return linkedHashSet;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.groupchat.mention2group.Mention2GroupViewModel", "getMentionSet", "java/lang/Exception", ProfileManager.VERSION);
            C1053070dOw.LIZ("zyh comment Mention2GroupViewModel getMentionList error " + e).LIZLLL();
            return new LinkedHashSet();
        }
    }

    public final void pl1(List list, Set set, boolean z) {
        ArrayList arrayList;
        if (set != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
        } else {
            arrayList = new ArrayList();
        }
        if (z) {
            ll1(AFLambdaS382S0000000_24.get$arr$(37));
        } else if (list != null && !list.isEmpty()) {
            ll1(new ALambdaS497S0200000_24(arrayList, (List<String>) list, (List<? extends Conversation>) 43));
        } else {
            ll1(new ALambdaS908S0100000_24(arrayList, (List<ICommentItem>) 222));
        }
    }

    public static void ol1(Mention2GroupViewModel mention2GroupViewModel, String scene, String str, Boolean bool, Conversation conversation, int i) {
        Double dValueOf;
        MentionEditText.MentionSpan[] mentionText;
        Integer numValueOf;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            conversation = null;
        }
        mention2GroupViewModel.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh comment Mention2GroupModule tryQueryAndUpdateButton enter_from:");
        sb.append(mention2GroupViewModel.g.q);
        sb.append(" scene");
        sb.append(scene);
        sb.append(' ');
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(mention2GroupViewModel.g.d);
        if (awemeLIZIZ != null) {
            dValueOf = Double.valueOf(awemeLIZIZ.lowActiveRecommendShareScoreRate);
        } else {
            dValueOf = null;
        }
        sb.append(dValueOf);
        C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
        mention2GroupViewModel.pl1(null, null, true);
        Job job = mention2GroupViewModel.k;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        String str2 = mention2GroupViewModel.g.q;
        if (str2 != null) {
            ArrayList<String> arrayList = IMComment2GroupEnableEnterFromListSetting.LIZ;
            if (((ArrayList) IMComment2GroupEnableEnterFromListSetting.LIZIZ.getValue()).contains(str2)) {
                Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(mention2GroupViewModel.g.d);
                if (awemeLIZIZ2 == null) {
                    C1053070dOw.LIZIZ("zyh comment Mention2GroupModule 不存在aweme").LIZLLL();
                    return;
                }
                double d = awemeLIZIZ2.lowActiveRecommendShareScoreRate;
                if (Intrinsics.areEqual(str2, "homepage_hot") && d < ((Number) IMComment2GroupShareScoreRateThreShold.LIZ.getValue()).doubleValue()) {
                    C1053070dOw.LIZIZ("zyh comment 主feed场景 Mention2GroupModule 分享分不满足").LIZLLL();
                    return;
                }
                if (AccountProxyService.userService().getCurUser().isBusinessAccount()) {
                    C1053070dOw.LIZIZ("zyh comment Mention2GroupModule 当前用户是B号").LIZLLL();
                    return;
                }
                MentionEditText mentionEditText = (MentionEditText) mention2GroupViewModel.j.getValue();
                if (mentionEditText != null && (mentionText = mentionEditText.getMentionText()) != null && (numValueOf = Integer.valueOf(mentionText.length)) != null && numValueOf.intValue() >= 2) {
                    if (conversation != null) {
                        C1053070dOw.LIZIZ("zyh comment Mention2GroupModule 建群成功，直接展示分享群聊").LIZLLL();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(conversation);
                        mention2GroupViewModel.pl1(arrayList2, mention2GroupViewModel.nl1(bool, str), false);
                        return;
                    }
                    mention2GroupViewModel.k = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(mention2GroupViewModel), Dispatchers.getMain(), null, new Mention2GroupViewModel$queryOnlyMentionSocialGroup$1(mention2GroupViewModel, str, bool, null), 2, null);
                    return;
                }
                C1053070dOw.LIZIZ("zyh comment Mention2GroupModule mention count insufficient ").LIZLLL();
                return;
            }
        }
        C1053070dOw.LIZIZ("zyh comment Mention2GroupModule enter_from不满足要求").LIZLLL();
    }
}
