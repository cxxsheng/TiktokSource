package com.ss.android.ugc.aweme.social.at;

import X.C05FK;
import X.C0O3W;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1044620dBJ;
import X.C1048760dHz;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1052570dO8;
import X.C1052580dO9;
import X.C1053220dPB;
import X.C1054510dRG;
import X.C1055690dTA;
import X.C1056400dUJ;
import X.C1058720dY3;
import X.C1062710deU;
import X.C1062730deW;
import X.C1062780deb;
import X.C1062810dee;
import X.C1062820def;
import X.C1062840deh;
import X.C1062850dei;
import X.C1062860dej;
import X.C1062870dek;
import X.C1062910deo;
import X.C1062920dep;
import X.C1063120df9;
import X.C1918420zuf;
import X.C1918430zug;
import X.C778680UZr;
import X.InterfaceC1049390dJ0;
import X.InterfaceC1049520dJD;
import X.InterfaceC1051350dMA;
import X.InterfaceC1055700dTB;
import X.InterfaceC1056560dUZ;
import X.InterfaceC1058400dXX;
import X.InterfaceC1058800dYB;
import X.InterfaceC1058900dYL;
import X.InterfaceC1062770dea;
import X.InterfaceC1062900den;
import X.InterfaceC1062950des;
import X.InterfaceC1062970deu;
import X.InterfaceC1063170dfE;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS162S0100000_24;
import Y.ASListenerS15S0100000_24;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentComponentCommunicateNewSettings;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLayout;
import com.ss.android.ugc.aweme.social.at.ui.CommentAtSearchLoadingView;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class BaseAtModule2 extends BaseCmtInputModule<C1062730deW, C1062710deU> implements IMentionView, InterfaceC1058400dXX, InterfaceC1062950des {
    public final FragmentActivity A;
    public C1062840deh B;
    public IUserActiveViewModel C;
    public C1062860dej D;
    public SummonFriendList E;
    public final List<SummonFriendItem> F;
    public boolean G;
    public boolean H;
    public final Set<InterfaceC1063170dfE> I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12699J;
    public final Set<String> K;
    public InterfaceC1062900den L;
    public boolean M;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f12700m;
    public DmtTextView n;
    public CommentAtSearchLoadingView o;
    public ViewGroup p;
    public CommentAtSearchLayout q;
    public View r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12701t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;
    public FadeImageView y;
    public final Lazy z;

    public void A91(int i) {
    }

    public abstract void LJJIJ();

    public abstract void dismiss();

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void initView() {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItemByUid(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.InterfaceC1058400dXX
    public final boolean BE0() {
        return this.v;
    }

    public CommentAtSearchLayout LJJIJL() {
        return this.q;
    }

    public CommentAtSearchLoadingView LJJIJLIJ() {
        return this.o;
    }

    public DmtTextView LJJIL() {
        return this.n;
    }

    public RecyclerView LJJJIL() {
        return this.f12700m;
    }

    @Override // X.InterfaceC1058800dYB
    public final InterfaceC1062900den gd0() {
        return this.L;
    }

    public final CommentMentionEditText LJJIZ() {
        return (CommentMentionEditText) this.z.getValue();
    }

    @Override // X.InterfaceC1058400dXX
    public final MentionHintHelper VR0() {
        return (MentionHintHelper) this.f12699J.getValue();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void loadDefaultUsers() {
        LJJJJJ(this.M, false);
        this.M = false;
    }

    public final void LJJJJIZL() {
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        IImUserActiveService userActiveStatusService;
        if (this.C == null) {
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(this.A, UserActiveFetchScene.COMMENT_MENTION_LIST);
            } else {
                iUserActiveViewModelLIZJ = null;
            }
            this.C = iUserActiveViewModelLIZJ;
        }
    }

    @Override // X.InterfaceC1058400dXX
    public final boolean j41() {
        ViewGroup viewGroup = this.p;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            return true;
        }
        CommentAtSearchLayout commentAtSearchLayoutLJJIJL = LJJIJL();
        if (commentAtSearchLayoutLJJIJL != null && commentAtSearchLayoutLJJIJL.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onDestroy() {
        ((LinkedHashMap) C1062820def.LIZIZ).clear();
        ((ArrayList) C1062820def.LIZJ).clear();
        ((LinkedHashMap) C778680UZr.LIZIZ).clear();
    }

    @Override // X.InterfaceC1058400dXX
    public final boolean tu() {
        InputFunctionConfig inputFunctionConfig = this.e.A;
        boolean z = false;
        if (inputFunctionConfig != null && inputFunctionConfig.isAtDisabled()) {
            z = true;
        }
        return !z;
    }

    public final boolean LJJIJIIJI() {
        InputFunctionConfig inputFunctionConfig;
        if (!AccountProxyService.userService().isLogin() || ((inputFunctionConfig = this.e.A) != null && inputFunctionConfig.isAtDisabled())) {
            return false;
        }
        CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
        if (commentMentionEditTextLJJIZ != null) {
            commentMentionEditTextLJJIZ.getTextExtraStructList();
        }
        return true;
    }

    public final void LJJJJZI() {
        CommentMentionEditText commentMentionEditTextLJJIZ;
        MentionEditText.MentionSpan[] mentionText;
        String str;
        if (this.L != null && (commentMentionEditTextLJJIZ = LJJIZ()) != null && (mentionText = commentMentionEditTextLJJIZ.getMentionText()) != null) {
            for (MentionEditText.MentionSpan mentionSpan : mentionText) {
                InterfaceC1062900den interfaceC1062900den = this.L;
                if (interfaceC1062900den != null) {
                    if (mentionSpan == null || (str = mentionSpan.a) == null) {
                        str = "";
                    }
                    interfaceC1062900den.LJIIJJI(str, true);
                }
            }
        }
    }

    public final void LJJJLIIL() {
        RecyclerView.LayoutManager layoutManager;
        C1062840deh c1062840deh = this.B;
        if (c1062840deh != null && c1062840deh.getItemCount() > 0) {
            RecyclerView recyclerViewLJJJIL = LJJJIL();
            if (recyclerViewLJJJIL != null) {
                recyclerViewLJJJIL.scrollToPosition(0);
            }
            RecyclerView recyclerViewLJJJIL2 = LJJJIL();
            if (recyclerViewLJJJIL2 != null && (layoutManager = recyclerViewLJJJIL2.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            }
        }
    }

    public void LJJLI() {
        this.G = true;
        this.M = true;
        int i = 0;
        if (this.f12701t) {
            FadeImageView fadeImageView = this.y;
            if (fadeImageView != null) {
                TimonTransmit.android_view_View_post(fadeImageView, new Runnable() { // from class: X.0der
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAtModule2 baseAtModule2 = this.a;
                        baseAtModule2.LJJJJZ(baseAtModule2.u);
                    }
                });
            }
            this.f12701t = false;
        }
        FadeImageView fadeImageView2 = this.y;
        if (fadeImageView2 != null) {
            InputFunctionConfig inputFunctionConfig = this.e.A;
            if (inputFunctionConfig != null && inputFunctionConfig.isAtDisabled()) {
                i = 8;
            }
            fadeImageView2.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showFooter() {
        C1062840deh c1062840deh = this.B;
        if (c1062840deh != null) {
            c1062840deh.LLLLLLLLLL();
        }
        C1062840deh c1062840deh2 = this.B;
        if (c1062840deh2 != null) {
            CommentAtSearchLoadingView commentAtSearchLoadingView = c1062840deh2.z;
            if (commentAtSearchLoadingView != null) {
                commentAtSearchLoadingView.setVisibility(8);
            }
            TextView textView = c1062840deh2.A;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        String strLJJJJI = LJJJJI(true);
        if (strLJJJJI != null) {
            this.K.add(strLJJJJI);
        }
    }

    @Override // X.InterfaceC1058400dXX
    public final void tv() {
        C1062840deh c1062840deh;
        Collection collection;
        String strLJJJJI = LJJJJI(true);
        if (strLJJJJI == null) {
            dismiss();
            return;
        }
        C1062840deh c1062840deh2 = this.B;
        if (c1062840deh2 != null) {
            c1062840deh2.G = strLJJJJI;
        }
        if (Intrinsics.areEqual(strLJJJJI, "") || ((c1062840deh = this.B) != null && (collection = c1062840deh.mItems) != null && !collection.isEmpty())) {
            LJJJLL(true);
        }
        if (TextUtils.isEmpty(strLJJJJI)) {
            loadDefaultUsers();
        } else {
            LJJJJL(strLJJJJI, false);
        }
    }

    public final boolean LJJIJIL() {
        Editable text;
        Integer numValueOf;
        Integer numValueOf2;
        CommentMentionEditText commentMentionEditTextLJJIZ;
        MentionEditText.MentionSpan[] mentionText;
        Integer numValueOf3;
        CommentMentionEditText commentMentionEditTextLJJIZ2 = LJJIZ();
        if (commentMentionEditTextLJJIZ2 != null) {
            text = commentMentionEditTextLJJIZ2.getText();
        } else {
            text = null;
        }
        if (text == null || text.length() == 0) {
            return false;
        }
        CommentMentionEditText commentMentionEditTextLJJIZ3 = LJJIZ();
        if (commentMentionEditTextLJJIZ3 != null) {
            numValueOf = Integer.valueOf(commentMentionEditTextLJJIZ3.getSelectionStart());
        } else {
            numValueOf = null;
        }
        CommentMentionEditText commentMentionEditTextLJJIZ4 = LJJIZ();
        if (commentMentionEditTextLJJIZ4 != null) {
            numValueOf2 = Integer.valueOf(commentMentionEditTextLJJIZ4.getSelectionEnd());
        } else {
            numValueOf2 = null;
        }
        if (Intrinsics.areEqual(numValueOf, numValueOf2) && (commentMentionEditTextLJJIZ = LJJIZ()) != null && (mentionText = commentMentionEditTextLJJIZ.getMentionText()) != null) {
            for (MentionEditText.MentionSpan mentionSpan : mentionText) {
                TextExtraStruct textExtraStruct = mentionSpan.d;
                if (textExtraStruct != null) {
                    numValueOf3 = Integer.valueOf(textExtraStruct.getEnd());
                } else {
                    numValueOf3 = null;
                }
                if (Intrinsics.areEqual(numValueOf3, numValueOf)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC1058400dXX
    public final void kD() {
        if (((MentionHintHelper) this.f12699J.getValue()).LJ) {
            return;
        }
        boolean zLJJIJIIJI = LJJIJIIJI();
        if (!this.v && !this.w && !this.x) {
            if (!zLJJIJIIJI) {
                if (LJJIJIL()) {
                    ue0();
                    return;
                }
                return;
            }
            CommentAtSearchLayout commentAtSearchLayoutLJJIJL = LJJIJL();
            if ((commentAtSearchLayoutLJJIJL != null && commentAtSearchLayoutLJJIJL.d) || !LJJIJIL()) {
                return;
            }
            if (this.L == null) {
                LJJIJIIJIL();
                LJJJLIIL();
            }
            tv();
            return;
        }
        this.x = false;
    }

    public void ue0() {
        Fragment fragment;
        CommentAtSearchLayout commentAtSearchLayoutLJJIJL = LJJIJL();
        if (commentAtSearchLayoutLJJIJL != null) {
            commentAtSearchLayoutLJJIJL.LIZ();
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.e.f2854m = false;
        if (!CommentComponentCommunicateNewSettings.LIZ()) {
            C1062780deb c1062780deb = InterfaceC1062770dea.f0;
            C1055690dTA c1055690dTA = this.e;
            c1062780deb.getClass();
            if (c1055690dTA != null && (fragment = c1055690dTA.e) != null) {
                Intrinsics.checkNotNull(fragment);
                InterfaceC1062770dea interfaceC1062770dea = (InterfaceC1062770dea) C1056400dUJ.LIZ(InterfaceC1062770dea.class, fragment);
                if (interfaceC1062770dea != null) {
                    interfaceC1062770dea.Qa0(0, false);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1062770dea interfaceC1062770dea2 = (InterfaceC1062770dea) this.a.al1(InterfaceC1062770dea.class);
        if (interfaceC1062770dea2 == null) {
            return;
        }
        interfaceC1062770dea2.Qa0(0, false);
    }

    public void LJJIJIIJIL() {
        String str;
        MentionEditText.MentionSpan[] mentionText;
        String str2;
        if (this.L != null) {
            return;
        }
        LJJJJIZL();
        if (this.L == null) {
            C1052230dNa.LIZJ("At: initPresenter");
            MentionService mentionService = MentionService.INSTANCE;
            CommentRoot<?> commentRoot = this.e.d;
            if (commentRoot == null || (str = commentRoot.LIZ) == null) {
                str = "";
            }
            InterfaceC1062900den interfaceC1062900denLIZJ = mentionService.LIZJ(1, 1, str, this);
            this.L = interfaceC1062900denLIZJ;
            if (interfaceC1062900denLIZJ != null) {
                interfaceC1062900denLIZJ.onCreate();
            }
            InterfaceC1062900den interfaceC1062900den = this.L;
            if (interfaceC1062900den != null) {
                interfaceC1062900den.LJIILJJIL(true);
            }
            CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
            if (commentMentionEditTextLJJIZ != null && (mentionText = commentMentionEditTextLJJIZ.getMentionText()) != null) {
                for (MentionEditText.MentionSpan mentionSpan : mentionText) {
                    InterfaceC1062900den interfaceC1062900den2 = this.L;
                    if (interfaceC1062900den2 != null) {
                        if (mentionSpan == null || (str2 = mentionSpan.a) == null) {
                            str2 = "";
                        }
                        interfaceC1062900den2.LJIIJJI(str2, true);
                    }
                }
            }
            InterfaceC1062900den interfaceC1062900den3 = this.L;
            if (interfaceC1062900den3 != null) {
                interfaceC1062900den3.LIZJ(this.I);
            }
        }
        LJJIJ();
        List<RecyclerView> listLJIJJLI = LJIJJLI();
        if (listLJIJJLI != null) {
            for (RecyclerView recyclerView : listLJIJJLI) {
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(this.A, 0, false));
                    recyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 14));
                }
            }
        }
        RecyclerView recyclerViewLJJJIL = LJJJIL();
        if (recyclerViewLJJJIL != null) {
            recyclerViewLJJJIL.setAdapter(this.B);
        }
        List<DmtTextView> listLJIILIIL = LJIILIIL();
        if (listLJIILIIL != null) {
            for (View view : listLJIILIIL) {
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4001));
                }
            }
        }
        C1062840deh c1062840deh = this.B;
        if (c1062840deh != null) {
            c1062840deh.LLLLLIL("");
        }
        C1062840deh c1062840deh2 = this.B;
        if (c1062840deh2 != null) {
            c1062840deh2.o = new InterfaceC1512505pI() { // from class: X.0deq
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    String strLJJJJI = this.a.LJJJJI(true);
                    if (strLJJJJI == null) {
                        strLJJJJI = "";
                    }
                    if (TextUtils.isEmpty(strLJJJJI)) {
                        this.a.LJJJJJ(false, true);
                    } else {
                        this.a.LJJJJL(strLJJJJI, true);
                    }
                }
            };
            c1062840deh2.B = new C05FK() { // from class: X.0ded
                @Override // X.C05FK
                public final void LIZ(int i, C1062920dep summonFriendItem) {
                    Editable text;
                    int selectionStart;
                    boolean zLIZ;
                    SummonFriendList summonFriendListLJIIIIZZ;
                    LogPbBean logPbBean;
                    String imprId;
                    String strLJIILL;
                    String strLJIILL2;
                    String str3;
                    C1062840deh c1062840deh3;
                    String strLJIILL3;
                    Set<String> setLIZIZ;
                    String strLJIILL4;
                    Intrinsics.checkNotNullParameter(summonFriendItem, "summonFriendItem");
                    BaseAtModule2 baseAtModule2 = this.LIZ;
                    CommentAtSearchLayout commentAtSearchLayoutLJJIJL = baseAtModule2.LJJIJL();
                    int length = 0;
                    if (commentAtSearchLayoutLJJIJL != null && commentAtSearchLayoutLJJIJL.c) {
                        return;
                    }
                    C1062840deh c1062840deh4 = baseAtModule2.B;
                    if (c1062840deh4 != null && c1062840deh4.E == 1) {
                        baseAtModule2.ue0();
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ2 = baseAtModule2.LJJIZ();
                    String strLJIIL = null;
                    if (commentMentionEditTextLJJIZ2 != null) {
                        text = commentMentionEditTextLJJIZ2.getText();
                    } else {
                        text = null;
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ3 = baseAtModule2.LJJIZ();
                    if (commentMentionEditTextLJJIZ3 != null) {
                        selectionStart = commentMentionEditTextLJJIZ3.getSelectionStart();
                    } else {
                        selectionStart = 0;
                    }
                    String strLJJJJI = baseAtModule2.LJJJJI(false);
                    String str4 = "";
                    if (strLJJJJI == null) {
                        strLJJJJI = "";
                    }
                    if (text != null) {
                        text.delete(selectionStart - strLJJJJI.length(), selectionStart);
                    }
                    User userLIZIZ = C1918420zuf.LIZIZ(summonFriendItem.LIZ());
                    if (userLIZIZ == null) {
                        return;
                    }
                    if (!summonFriendItem.LJ || ((c1062840deh3 = baseAtModule2.B) != null && c1062840deh3.E == 1)) {
                        String nickname = userLIZIZ.getNickname();
                        int followStatus = userLIZIZ.getFollowStatus();
                        baseAtModule2.v = true;
                        CommentMentionEditText commentMentionEditTextLJJIZ4 = baseAtModule2.LJJIZ();
                        if (commentMentionEditTextLJJIZ4 != null) {
                            String strLIZIZ = C10W6.LIZIZ(userLIZIZ);
                            C1918430zug c1918430zugLIZ = summonFriendItem.LIZ();
                            if (c1918430zugLIZ != null) {
                                strLJIILL2 = c1918430zugLIZ.LJIILL();
                            } else {
                                strLJIILL2 = null;
                            }
                            C1918430zug c1918430zugLIZ2 = summonFriendItem.LIZ();
                            if (c1918430zugLIZ2 != null) {
                                strLJIIL = c1918430zugLIZ2.LJIIL();
                            }
                            C1062840deh c1062840deh5 = baseAtModule2.B;
                            if (c1062840deh5 == null || (str3 = c1062840deh5.F) == null) {
                                str3 = "";
                            }
                            zLIZ = C1065430dis.LIZ(commentMentionEditTextLJJIZ4, new C1065440dit(followStatus, strLIZIZ, strLJIILL2, strLJIIL, str3));
                        } else {
                            zLIZ = false;
                        }
                        baseAtModule2.v = false;
                        if (zLIZ) {
                            InterfaceC1062900den interfaceC1062900den4 = baseAtModule2.L;
                            if (interfaceC1062900den4 != null) {
                                C1918430zug c1918430zugLIZ3 = summonFriendItem.LIZ();
                                if (c1918430zugLIZ3 == null || (strLJIILL = c1918430zugLIZ3.LJIILL()) == null) {
                                    strLJIILL = "";
                                }
                                interfaceC1062900den4.LJIIJJI(strLJIILL, true);
                            }
                            InterfaceC1062900den interfaceC1062900den5 = baseAtModule2.L;
                            if (interfaceC1062900den5 != null && (summonFriendListLJIIIIZZ = interfaceC1062900den5.LJIIIIZZ()) != null && (logPbBean = summonFriendListLJIIIIZZ.getLogPbBean()) != null && (imprId = logPbBean.getImprId()) != null) {
                                str4 = imprId;
                            }
                            C1062810dee.LJI(str4);
                            InterfaceC1062900den interfaceC1062900den6 = baseAtModule2.L;
                            if (interfaceC1062900den6 != null) {
                                interfaceC1062900den6.LIZLLL();
                            }
                            SugMonitorBean sugMonitorBean = summonFriendItem.LIZLLL;
                            if (sugMonitorBean != null) {
                                C1055690dTA c1055690dTA = baseAtModule2.e;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("words_source", "mention_sug");
                                eventMapBuilderNewBuilder.appendParam("search_position", UGCMonitor.EVENT_COMMENT);
                                eventMapBuilderNewBuilder.appendParam("impr_id", sugMonitorBean.getImprId());
                                eventMapBuilderNewBuilder.appendParam("query_id", sugMonitorBean.getQueryId());
                                eventMapBuilderNewBuilder.appendParam("raw_query", sugMonitorBean.getRawQuery());
                                eventMapBuilderNewBuilder.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
                                eventMapBuilderNewBuilder.appendParam("group_id", sugMonitorBean.getGroupId());
                                eventMapBuilderNewBuilder.appendParam("words_content", sugMonitorBean.getWordContent());
                                eventMapBuilderNewBuilder.appendParam("words_position", sugMonitorBean.getWordPosition());
                                if (CommentOptForCommentTrack.LIZ()) {
                                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                    C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055690dTA, SupportedCmtTrackChainEvents.TRENDING_WORDS_CLICK);
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchTrendingWordsClick", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", "0");
                            }
                            InterfaceC1055700dTB interfaceC1055700dTB = baseAtModule2.e.E;
                            if (interfaceC1055700dTB != null) {
                                int length2 = strLJJJJI.length();
                                if (nickname != null) {
                                    length = nickname.length();
                                }
                                int i2 = i + 1;
                                interfaceC1055700dTB.LJI(new C1055020dS5("board_head", length2, length, i2, strLJJJJI, userLIZIZ, i2));
                            }
                            InterfaceC1055700dTB interfaceC1055700dTB2 = baseAtModule2.e.E;
                            if (interfaceC1055700dTB2 == null) {
                                return;
                            }
                            interfaceC1055700dTB2.LJ();
                            return;
                        }
                        DmtToast.makeNeutralToast(baseAtModule2.A, R.string.__res_0x7f1105c2).show();
                        return;
                    }
                    baseAtModule2.w = true;
                    InterfaceC1062900den interfaceC1062900den7 = baseAtModule2.L;
                    if (interfaceC1062900den7 != null) {
                        C1918430zug c1918430zugLIZ4 = summonFriendItem.LIZ();
                        if (c1918430zugLIZ4 == null || (strLJIILL4 = c1918430zugLIZ4.LJIILL()) == null) {
                            strLJIILL4 = "";
                        }
                        interfaceC1062900den7.LJIIJJI(strLJIILL4, false);
                    }
                    InterfaceC1062900den interfaceC1062900den8 = baseAtModule2.L;
                    if (interfaceC1062900den8 == null || (setLIZIZ = interfaceC1062900den8.LIZIZ()) == null || setLIZIZ.isEmpty()) {
                        baseAtModule2.ue0();
                    }
                    CommentMentionEditText commentMentionEditTextLJJIZ5 = baseAtModule2.LJJIZ();
                    if (commentMentionEditTextLJJIZ5 != null) {
                        C1918430zug c1918430zugLIZ5 = summonFriendItem.LIZ();
                        if (c1918430zugLIZ5 != null && (strLJIILL3 = c1918430zugLIZ5.LJIILL()) != null) {
                            str4 = strLJIILL3;
                        }
                        commentMentionEditTextLJJIZ5.LJFF(str4);
                    }
                    baseAtModule2.w = false;
                }
            };
            CommentColorMode commentColorMode = this.e.g;
            Intrinsics.checkNotNullParameter(commentColorMode, "<set-?>");
            c1062840deh2.D = commentColorMode;
        }
        C1062840deh c1062840deh3 = this.B;
        if (c1062840deh3 != null) {
            c1062840deh3.C = new InterfaceC1062970deu() { // from class: X.0deg
                @Override // X.InterfaceC1062970deu
                public final void LIZ(List<C1062920dep> multipleMention) {
                    String str3;
                    int length;
                    Intrinsics.checkNotNullParameter(multipleMention, "multipleMention");
                    TrackerAttributionWrapper.LIZLLL("click_recent_mention", "com.ss.android.ugc.aweme.social.at.BaseAtModule2", "com.ss.android.ugc.aweme.social.at.BaseAtModule2$initAdapterLastMultipleMentionClickListener$1", "onClickItem", "(Ljava/util/List;)V", "0");
                    BaseAtModule2 baseAtModule2 = this.LIZ;
                    baseAtModule2.H = true;
                    SummonFriendList summonFriendList = baseAtModule2.E;
                    if (summonFriendList != null) {
                        baseAtModule2.showDefaultUserList(summonFriendList, false);
                    }
                    BaseAtModule2 baseAtModule22 = this.LIZ;
                    int i = 0;
                    for (Object obj : multipleMention) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1062920dep c1062920dep = (C1062920dep) obj;
                        User userLIZIZ = C1918420zuf.LIZIZ(c1062920dep.LIZ());
                        if (userLIZIZ != null) {
                            baseAtModule22.v = true;
                            CommentMentionEditText commentMentionEditTextLJJIZ2 = baseAtModule22.LJJIZ();
                            if (commentMentionEditTextLJJIZ2 != null) {
                                if (C1065430dis.LIZ(commentMentionEditTextLJJIZ2, new C1065440dit(userLIZIZ.getFollowStatus(), C10W6.LIZIZ(userLIZIZ), userLIZIZ.getUid(), userLIZIZ.getSecUid(), "recent_aggregate"))) {
                                    InterfaceC1062900den interfaceC1062900den4 = baseAtModule22.L;
                                    String str4 = "";
                                    if (interfaceC1062900den4 != null) {
                                        String uid = userLIZIZ.getUid();
                                        if (uid == null) {
                                            uid = "";
                                        }
                                        interfaceC1062900den4.LJIIJJI(uid, true);
                                    }
                                    InterfaceC1055700dTB interfaceC1055700dTB = baseAtModule22.e.E;
                                    if (interfaceC1055700dTB != null) {
                                        String nickname = userLIZIZ.getNickname();
                                        if (nickname != null) {
                                            length = nickname.length();
                                        } else {
                                            length = 0;
                                        }
                                        interfaceC1055700dTB.LJI(new C1055020dS5("recent_mention", 0, length, 1, "", userLIZIZ, 1));
                                    }
                                    InterfaceC1055700dTB interfaceC1055700dTB2 = baseAtModule22.e.E;
                                    if (interfaceC1055700dTB2 != null) {
                                        interfaceC1055700dTB2.LJ();
                                    }
                                    C1062820def c1062820def = C1062820def.LIZ;
                                    C1062840deh c1062840deh4 = baseAtModule22.B;
                                    String str5 = null;
                                    if (c1062840deh4 != null) {
                                        str3 = c1062840deh4.F;
                                    } else {
                                        str3 = null;
                                    }
                                    if (TextUtils.isEmpty(str3)) {
                                        str5 = "input";
                                    } else {
                                        C1062840deh c1062840deh5 = baseAtModule22.B;
                                        if (c1062840deh5 != null) {
                                            str5 = c1062840deh5.F;
                                        }
                                    }
                                    CommentRoot<?> commentRoot2 = baseAtModule22.e.d;
                                    String strLJJJJI = baseAtModule22.LJJJJI(true);
                                    if (strLJJJJI != null) {
                                        str4 = strLJJJJI;
                                    }
                                    C1055690dTA c1055690dTA = baseAtModule22.e;
                                    c1062820def.LIZIZ(new C1062850dei(str5, commentRoot2, str4, i2, true, c1055690dTA.f2865t ? 1 : 0, c1055690dTA.q, c1055690dTA, c1062920dep, 2066));
                                }
                            }
                            baseAtModule22.v = false;
                        }
                        i = i2;
                    }
                }
            };
        }
    }

    public final void LJJJJLI() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        List<T> list;
        C1062840deh c1062840deh;
        List<T> list2;
        List listSubList;
        String str;
        String str2;
        String strLJIILL;
        RecyclerView recyclerViewLJJJIL = LJJJIL();
        if (recyclerViewLJJJIL != null) {
            layoutManager = recyclerViewLJJJIL.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition() + 1;
            C1062840deh c1062840deh2 = this.B;
            if (c1062840deh2 != null && (list = c1062840deh2.mItems) != 0) {
                int size = list.size();
                if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < size && iFindLastVisibleItemPosition >= 0 && iFindLastVisibleItemPosition < size && iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition && (c1062840deh = this.B) != null && (list2 = c1062840deh.mItems) != 0 && (listSubList = list2.subList(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition)) != null) {
                    int i = 0;
                    for (Object obj : listSubList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1062920dep c1062920dep = (C1062920dep) obj;
                        C1062820def c1062820def = C1062820def.LIZ;
                        C1062840deh c1062840deh3 = this.B;
                        if (c1062840deh3 != null) {
                            str = c1062840deh3.F;
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str2 = "input";
                        } else {
                            C1062840deh c1062840deh4 = this.B;
                            if (c1062840deh4 != null) {
                                str2 = c1062840deh4.F;
                            } else {
                                str2 = null;
                            }
                        }
                        CommentRoot<?> commentRoot = this.e.d;
                        String strLJJJJI = LJJJJI(true);
                        if (strLJJJJI == null) {
                            strLJJJJI = "";
                        }
                        C1055690dTA c1055690dTA = this.e;
                        c1062820def.LIZIZ(new C1062850dei(str2, commentRoot, strLJJJJI, i + iFindFirstVisibleItemPosition + 1, false, c1055690dTA.f2865t ? 1 : 0, c1055690dTA.q, c1055690dTA, c1062920dep, 2130));
                        C778680UZr c778680UZr = C778680UZr.LIZ;
                        Intrinsics.checkNotNull(c1062920dep);
                        String strLJJJJI2 = LJJJJI(true);
                        if (strLJJJJI2 == null) {
                            strLJJJJI2 = "";
                        }
                        SugMonitorBean sugMonitorBean = c1062920dep.LIZLLL;
                        C1055690dTA commentTrackNode = this.e;
                        synchronized (c778680UZr) {
                            Intrinsics.checkNotNullParameter(commentTrackNode, "commentTrackNode");
                            if (sugMonitorBean != null) {
                                C1918430zug c1918430zugLIZ = c1062920dep.LIZ();
                                if (c1918430zugLIZ == null || (strLJIILL = c1918430zugLIZ.LJIILL()) == null) {
                                    strLJIILL = "";
                                }
                                Map<String, Set<String>> map = C778680UZr.LIZIZ;
                                Set set = (Set) ((LinkedHashMap) map).get(strLJJJJI2);
                                if (set == null || !set.contains(strLJIILL)) {
                                    C1062810dee.LJFF(sugMonitorBean, commentTrackNode);
                                    Set<String> linkedHashSet = (Set) ((LinkedHashMap) map).get(strLJJJJI2);
                                    if (linkedHashSet == null) {
                                        linkedHashSet = new LinkedHashSet<>();
                                    }
                                    map.put(strLJJJJI2, linkedHashSet);
                                    Set set2 = (Set) ((LinkedHashMap) map).get(strLJJJJI2);
                                    if (set2 != null) {
                                        set2.add(strLJIILL);
                                    }
                                }
                            }
                        }
                        i = i2;
                    }
                }
            }
        }
    }

    public final void LJJJZ(String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.u = str2;
        C1062840deh c1062840deh = this.B;
        if (c1062840deh != null) {
            if (str == null) {
                str = "";
            }
            c1062840deh.F = str;
        }
    }

    @Override // X.InterfaceC1058800dYB
    public final void g51(C1063120df9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1062900den interfaceC1062900den = this.L;
        if (interfaceC1062900den != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(listener);
            interfaceC1062900den.LIZJ(linkedHashSet);
            return;
        }
        this.I.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FadeImageView fadeImageViewPE;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (C1044620dBJ.LJJJJJ(this.e.e)) {
            Fragment fragment = this.e.e;
            Intrinsics.checkNotNull(fragment);
            C1056400dUJ.LIZJ(C1058720dY3.class, fragment, new AObjectS162S0100000_24(this, 136));
        }
        InterfaceC1049520dJD interfaceC1049520dJD = this.e.B;
        if (interfaceC1049520dJD != null) {
            MentionHintHelper mentionHintHelper = (MentionHintHelper) this.f12699J.getValue();
            mentionHintHelper.getClass();
            mentionHintHelper.LJFF = interfaceC1049520dJD;
        }
        C1048760dHz c1048760dHz = InterfaceC1049390dJ0.LLZLL;
        C1055690dTA c1055690dTA = this.e;
        c1048760dHz.getClass();
        InterfaceC1049390dJ0 interfaceC1049390dJ0LIZ = C1048760dHz.LIZ(c1055690dTA);
        if (interfaceC1049390dJ0LIZ != null) {
            fadeImageViewPE = interfaceC1049390dJ0LIZ.pE();
        } else {
            fadeImageViewPE = null;
        }
        this.y = fadeImageViewPE;
        if (fadeImageViewPE != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(fadeImageViewPE, new ACListenerS40S0100000_2(this, 4002));
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0deZ
            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            @Override // X.InterfaceC1056560dUZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEventReceive(X.C08TW r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    boolean r0 = r5 instanceof X.C1049730dJY
                    r3 = 1
                    if (r0 == 0) goto L30
                    com.ss.android.ugc.aweme.social.at.BaseAtModule2 r2 = r4.LIZ
                    X.0dJY r5 = (X.C1049730dJY) r5
                    android.os.Bundle r1 = r5.LIZ
                    if (r1 == 0) goto L1d
                    r2.getClass()
                    java.lang.String r0 = "enter_method"
                    java.lang.String r0 = r1.getString(r0)
                    if (r0 != 0) goto L1f
                L1d:
                    java.lang.String r0 = ""
                L1f:
                    r2.u = r0
                    if (r1 == 0) goto L2e
                    java.lang.String r0 = "clickType"
                    int r0 = r1.getInt(r0)
                    if (r0 != 0) goto L2e
                L2b:
                    r2.f12701t = r3
                L2d:
                    return
                L2e:
                    r3 = 0
                    goto L2b
                L30:
                    X.0dJb r0 = X.C1049760dJb.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto L3e
                    com.ss.android.ugc.aweme.social.at.BaseAtModule2 r0 = r4.LIZ
                    r0.LJJLI()
                    return
                L3e:
                    X.0dJa r0 = X.C1049750dJa.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto L2d
                    com.ss.android.ugc.aweme.social.at.BaseAtModule2 r1 = r4.LIZ
                    r1.M = r3
                    kotlin.Lazy r0 = r1.f12699J
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper r0 = (com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper) r0
                    r0.hideMentionHint()
                    X.0den r0 = r1.L
                    if (r0 == 0) goto L5c
                    r0.LJIIL()
                L5c:
                    com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel r0 = r1.C
                    if (r0 == 0) goto L63
                    r0.Dz0()
                L63:
                    r0 = 0
                    r1.C = r0
                    X.0deh r1 = r1.B
                    if (r1 == 0) goto L2d
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1.setData(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1062760deZ.onEventReceive(X.08TW):void");
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    public void LJJJLL(boolean z) {
        Editable text;
        InterfaceC1062900den interfaceC1062900den;
        Set<String> setLIZIZ;
        CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
        if (commentMentionEditTextLJJIZ != null && (text = commentMentionEditTextLJJIZ.getText()) != null) {
            MentionEditText.MentionSpan[] mentionSpanArr = (MentionEditText.MentionSpan[]) text.getSpans(0, text.length(), MentionEditText.MentionSpan.class);
            if ((mentionSpanArr == null || mentionSpanArr.length == 0) && (interfaceC1062900den = this.L) != null && (setLIZIZ = interfaceC1062900den.LIZIZ()) != null) {
                Iterator it = new ArrayList(setLIZIZ).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    InterfaceC1062900den interfaceC1062900den2 = this.L;
                    if (interfaceC1062900den2 != null) {
                        interfaceC1062900den2.LJIIJJI(str, false);
                    }
                }
            }
        }
    }

    public final String LJJJJI(boolean z) {
        Editable editableText;
        int selectionStart;
        MentionEditText.MentionSpan[] mentionSpanArr;
        CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
        if (commentMentionEditTextLJJIZ == null || (editableText = commentMentionEditTextLJJIZ.getEditableText()) == null) {
            editableText = null;
        }
        CommentMentionEditText commentMentionEditTextLJJIZ2 = LJJIZ();
        if (commentMentionEditTextLJJIZ2 != null) {
            selectionStart = commentMentionEditTextLJJIZ2.getSelectionStart();
        } else {
            selectionStart = 0;
        }
        if (editableText != null && editableText.length() != 0 && selectionStart != 0) {
            Iterator<Integer> it = RangesKt___RangesKt.until(0, selectionStart).iterator();
            Integer num = null;
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (editableText != null && editableText.charAt(iIntValue) == '@') {
                    num = next;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (editableText != null && (mentionSpanArr = (MentionEditText.MentionSpan[]) editableText.getSpans(iIntValue2, selectionStart, MentionEditText.MentionSpan.class)) != null && mentionSpanArr.length != 0) {
                    return null;
                }
                String string = editableText.subSequence(iIntValue2 + 1, selectionStart).toString();
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "  ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) string, '\n', false, 2, (Object) null)) {
                    return null;
                }
                if (z) {
                    return StringsKt__StringsKt.trim((CharSequence) string).toString();
                }
                return string;
            }
        }
        return null;
    }

    public void LJJJJZ(String method) {
        Map<String, String> extraMobParams;
        String uid;
        String str;
        C1054510dRG c1054510dRGCd;
        User userLIZIZ;
        Editable text;
        Intrinsics.checkNotNullParameter(method, "method");
        LJJJZ(method);
        CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
        if (commentMentionEditTextLJJIZ != null && (text = commentMentionEditTextLJJIZ.getText()) != null) {
            CommentMentionEditText commentMentionEditTextLJJIZ2 = LJJIZ();
            Intrinsics.checkNotNull(commentMentionEditTextLJJIZ2);
            text.insert(commentMentionEditTextLJJIZ2.getSelectionStart(), "@");
        }
        C1055690dTA c1055690dTA = this.e;
        CommentMobParameters commentMobParameters = c1055690dTA.s;
        InterfaceC1051350dMA interfaceC1051350dMA = null;
        if (commentMobParameters != null) {
            extraMobParams = commentMobParameters.getExtraMobParams();
        } else {
            extraMobParams = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1055690dTA.q);
        CommentRoot<?> commentRoot = c1055690dTA.d;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        CommentRoot<?> commentRoot2 = c1055690dTA.d;
        if (commentRoot2 != null) {
            str = commentRoot2.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        CommentRoot<?> commentRoot3 = c1055690dTA.d;
        if (commentRoot3 != null) {
            commentRoot3.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(c1055690dTA.d));
        eventMapBuilderNewBuilder.appendParam(extraMobParams);
        InterfaceC1049520dJD interfaceC1049520dJD = c1055690dTA.B;
        if (interfaceC1049520dJD != null && (c1054510dRGCd = interfaceC1049520dJD.Cd()) != null) {
            interfaceC1051350dMA = c1054510dRGCd.LJFF;
        }
        C1053220dPB.LIZ(eventMapBuilderNewBuilder, interfaceC1051350dMA, SupportedCmtTrackChainEvents.CMT_MENTION_BUTTON_CLICK);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_mention_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMentionButtonClick", "(Lcom/ss/android/ugc/aweme/comment/keyboard/refactor/CmtInputContext;Ljava/util/Map;)V", ProfileManager.VERSION);
        C1041840d6p.LIZ(new C1041850d6q("input_at_tap", C0O3W.LIZIZ(this.e.e), this.e.d, null, false, 120), this.e);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItem(SummonFriendItem item) {
        String uid;
        List<T> list;
        String strLJIILL;
        C1062840deh c1062840deh;
        List<T> list2;
        C1062920dep c1062920dep;
        List<T> list3;
        Intrinsics.checkNotNullParameter(item, "item");
        User user = item.getUser();
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        C1062840deh c1062840deh2 = this.B;
        int size = 0;
        if (c1062840deh2 != null && (list = c1062840deh2.mItems) != 0) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                C1918430zug c1918430zugLIZ = ((C1062920dep) it.next()).LIZ();
                if (c1918430zugLIZ != null) {
                    strLJIILL = c1918430zugLIZ.LJIILL();
                } else {
                    strLJIILL = null;
                }
                if (Intrinsics.areEqual(strLJIILL, uid)) {
                    if (i != -1) {
                        C1062840deh c1062840deh3 = this.B;
                        if (c1062840deh3 != null && (list3 = c1062840deh3.mItems) != 0) {
                            size = list3.size();
                        }
                        if (i <= size - 1 && (c1062840deh = this.B) != null && (list2 = c1062840deh.mItems) != 0 && (c1062920dep = (C1062920dep) list2.get(i)) != null) {
                            c1062920dep.LIZJ(C1918420zuf.LIZ(item.getUser()));
                            c1062920dep.LJ = item.isChecked();
                            C1062840deh c1062840deh4 = this.B;
                            if (c1062840deh4 != null) {
                                c1062840deh4.notifyItemChanged(i);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onSearchKeyChanged(String oldSearchKey, String newSearchKey) {
        Intrinsics.checkNotNullParameter(oldSearchKey, "oldSearchKey");
        Intrinsics.checkNotNullParameter(newSearchKey, "newSearchKey");
        if (TextUtils.isEmpty(newSearchKey)) {
            C1062840deh c1062840deh = this.B;
            if (c1062840deh != null) {
                c1062840deh.E = 0;
                return;
            }
            return;
        }
        C1062840deh c1062840deh2 = this.B;
        if (c1062840deh2 == null) {
            return;
        }
        c1062840deh2.E = 1;
    }

    public final void LJJJJJ(boolean z, boolean z2) {
        InterfaceC1062900den interfaceC1062900den = this.L;
        if (interfaceC1062900den != null) {
            interfaceC1062900den.LJIILIIL(z, z2);
        }
        C1055690dTA c1055690dTA = this.e;
        this.D = new C1062860dej(c1055690dTA.d, c1055690dTA.q, C1052570dO8.LIZ(c1055690dTA.r), this.L, System.currentTimeMillis(), "default", z2);
    }

    public final void LJJJJL(String str, boolean z) {
        InterfaceC1062900den interfaceC1062900den = this.L;
        if (interfaceC1062900den != null) {
            interfaceC1062900den.LJFF(str, false, z);
        }
        C1055690dTA c1055690dTA = this.e;
        this.D = new C1062860dej(c1055690dTA.d, c1055690dTA.q, C1052570dO8.LIZ(c1055690dTA.r), this.L, System.currentTimeMillis(), "search", z);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoading(String keyword, boolean z) {
        C1062840deh c1062840deh;
        Collection collection;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!z) {
            if (!Intrinsics.areEqual(keyword, "") && ((c1062840deh = this.B) == null || (collection = c1062840deh.mItems) == null || collection.isEmpty())) {
                return;
            }
            RecyclerView recyclerViewLJJJIL = LJJJIL();
            if (recyclerViewLJJJIL != null) {
                recyclerViewLJJJIL.setVisibility(8);
            }
            CommentAtSearchLoadingView commentAtSearchLoadingViewLJJIJLIJ = LJJIJLIJ();
            if (commentAtSearchLoadingViewLJJIJLIJ != null) {
                commentAtSearchLoadingViewLJJIJLIJ.LIZ(true);
            }
            CommentAtSearchLoadingView commentAtSearchLoadingViewLJJIJLIJ2 = LJJIJLIJ();
            if (commentAtSearchLoadingViewLJJIJLIJ2 == null) {
                return;
            }
            commentAtSearchLoadingViewLJJIJLIJ2.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showUserListError(String keyword, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (i == 1) {
            DmtTextView dmtTextViewLJJIL = LJJIL();
            if (dmtTextViewLJJIL != null) {
                dmtTextViewLJJIL.setVisibility(0);
            }
            RecyclerView recyclerViewLJJJIL = LJJJIL();
            if (recyclerViewLJJJIL != null) {
                recyclerViewLJJJIL.setVisibility(8);
            }
        } else {
            dismiss();
            C1062840deh c1062840deh = this.B;
            if (c1062840deh != null) {
                c1062840deh.setData(new ArrayList());
            }
        }
        LJJJJLL(Integer.valueOf(i), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAtModule2(C1055690dTA inputContext, C1062710deU viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.s = 52.0f;
        this.u = "";
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(inputContext, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.A = inputContext.b;
        this.F = new ArrayList();
        this.G = true;
        this.I = new LinkedHashSet();
        this.f12699J = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(this, inputContext, 99));
        this.K = new LinkedHashSet();
        this.M = true;
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1058400dXX.class, this, fragment);
            C1056400dUJ.LIZLLL(InterfaceC1058900dYL.class, this, fragment);
            C1056400dUJ.LIZLLL(InterfaceC1058800dYB.class, this, fragment);
        }
    }

    public final void LJJJJLL(Integer num, boolean z) {
        String strLIZ;
        String str;
        long jLongValue;
        int awemeType;
        String str2;
        Aweme awemeLIZIZ;
        C1062860dej c1062860dej = this.D;
        if (c1062860dej != null) {
            c1062860dej.LJIIIIZZ = Boolean.valueOf(z);
        }
        C1062860dej c1062860dej2 = this.D;
        if (c1062860dej2 != null) {
            c1062860dej2.LJIIIZ = num;
            c1062860dej2.LJFF = Long.valueOf(System.currentTimeMillis());
        }
        C1062860dej c1062860dej3 = this.D;
        if (c1062860dej3 != null) {
            CommentRoot<?> commentRoot = c1062860dej3.LIZ;
            String str3 = c1062860dej3.LIZIZ;
            boolean z2 = c1062860dej3.LJII;
            String str4 = c1062860dej3.LIZJ;
            InterfaceC1062900den interfaceC1062900den = c1062860dej3.LIZLLL;
            if (interfaceC1062900den == null || (strLIZ = interfaceC1062900den.LIZ()) == null) {
                strLIZ = "unknown";
            }
            String str5 = c1062860dej3.LJI;
            if (c1062860dej3.LJIIJ) {
                str = "timeout";
            } else {
                Boolean bool = c1062860dej3.LJIIIIZZ;
                if (bool == null) {
                    str = "null";
                } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str = "success";
                } else {
                    str = "fail";
                }
            }
            Integer num2 = c1062860dej3.LJIIIZ;
            Long l = c1062860dej3.LJFF;
            if (l == null) {
                jLongValue = -1;
            } else {
                Intrinsics.checkNotNull(l);
                jLongValue = l.longValue() - c1062860dej3.LJ;
            }
            C1062870dek c1062870dek = new C1062870dek(commentRoot, str3, z2, str4, strLIZ, str5, str, num2, jLongValue);
            CommentRoot<?> commentRoot2 = c1062870dek.LIZ;
            if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                awemeType = awemeLIZIZ.getAwemeType();
            } else {
                awemeType = -2;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1062870dek.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("result", c1062870dek.LJI);
            eventMapBuilderNewBuilder.appendParam("publish_scene", c1062870dek.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("is_load_more", Boolean.valueOf(c1062870dek.LIZJ));
            eventMapBuilderNewBuilder.appendParam("at_strategy", c1062870dek.LJ);
            eventMapBuilderNewBuilder.appendParam("at_action", c1062870dek.LJFF);
            CommentRoot<?> commentRoot3 = c1062870dek.LIZ;
            if (commentRoot3 != null) {
                str2 = commentRoot3.LIZ;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
            eventMapBuilderNewBuilder.appendParam("duration", c1062870dek.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("error_code", c1062870dek.LJII);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("monitor_show_at_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentLoadStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentLoadStatistics", "sendAtListMonitorMob", "(Lcom/ss/android/ugc/aweme/social/at/statistics/AtListMonitorMobParams;)V", ProfileManager.VERSION);
        }
        this.D = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDefaultUserList(com.ss.android.ugc.aweme.friends.model.SummonFriendList r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "users"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.friends.model.SummonFriendList r0 = r9.E
            r8 = 0
            if (r0 == 0) goto Lc0
            java.util.List r0 = r0.getRecentlyAtItems()
        Le:
            r4 = 1
            r3 = 0
            if (r0 == 0) goto Lba
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lba
            com.ss.android.ugc.aweme.friends.model.SummonFriendList r0 = r9.E
            if (r0 == 0) goto L22
            java.util.List r5 = r0.getRecentlyAtItems()
        L20:
            if (r5 != 0) goto L26
        L22:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L26:
            if (r11 != 0) goto L86
            java.util.List<com.ss.android.ugc.aweme.friends.model.SummonFriendItem> r2 = r9.F
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r1 = r2.size()
            int r0 = r5.size()
            if (r1 != r0) goto L74
            java.util.Iterator r7 = r2.iterator()
            r6 = 0
        L3b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r1 = r7.next()
            int r2 = r6 + 1
            if (r6 >= 0) goto L4c
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4c:
            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r1 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r1
            int r0 = r5.size()
            if (r6 >= r0) goto Lb8
            com.ss.android.ugc.aweme.profile.model.User r0 = r1.getUser()
            if (r0 == 0) goto Lb6
            java.lang.String r1 = r0.getUid()
        L5e:
            java.lang.Object r0 = r5.get(r6)
            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r0 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getUid()
        L6e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb8
        L74:
            java.util.List<com.ss.android.ugc.aweme.friends.model.SummonFriendItem> r0 = r9.F
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<com.ss.android.ugc.aweme.friends.model.SummonFriendItem> r0 = r9.F
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r5)
            r9.G = r4
            r9.M = r4
        L86:
            boolean r0 = r9.H
            if (r0 == 0) goto L8e
            r9.G = r3
            r9.H = r3
        L8e:
            boolean r0 = r9.G
            if (r0 != 0) goto La2
            java.util.List r2 = r10.getItems()
            if (r2 == 0) goto La2
            kotlin.jvm.internal.ALambdaS888S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 702(0x2be, float:9.84E-43)
            r1.<init>(r5, r0)
            kotlin.collections.CollectionsKt.removeAll(r2, r1)
        La2:
            if (r11 == 0) goto Lb1
            com.ss.android.ugc.aweme.friends.model.SummonFriendList r0 = r9.E
            if (r0 == 0) goto Lab
            r0.appendOtherSummonFriendList(r10)
        Lab:
            java.lang.String r0 = ""
            r9.LJJJLZIJ(r0, r10, r11)
            return
        Lb1:
            r9.E = r10
            goto Lab
        Lb4:
            r0 = r8
            goto L6e
        Lb6:
            r1 = r8
            goto L5e
        Lb8:
            r6 = r2
            goto L3b
        Lba:
            java.util.List r5 = r10.getRecentlyAtItems()
            goto L20
        Lc0:
            r0 = r8
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.at.BaseAtModule2.showDefaultUserList(com.ss.android.ugc.aweme.friends.model.SummonFriendList, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showSearchUserList(String keyword, SummonFriendList users, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        if (!z) {
            ((LinkedHashMap) C778680UZr.LIZIZ).clear();
        }
        LJJJLZIJ(keyword, users, z);
        LJJJLL(true);
        LJJJJLI();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoadComplete(String keyword, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!z) {
            if (z2) {
                RecyclerView recyclerViewLJJJIL = LJJJIL();
                if (recyclerViewLJJJIL != null) {
                    recyclerViewLJJJIL.setVisibility(0);
                }
            } else {
                RecyclerView recyclerViewLJJJIL2 = LJJJIL();
                if (recyclerViewLJJJIL2 != null) {
                    recyclerViewLJJJIL2.setVisibility(8);
                }
            }
            CommentAtSearchLoadingView commentAtSearchLoadingViewLJJIJLIJ = LJJIJLIJ();
            if (commentAtSearchLoadingViewLJJIJLIJ != null) {
                commentAtSearchLoadingViewLJJIJLIJ.LIZ(false);
            }
            CommentAtSearchLoadingView commentAtSearchLoadingViewLJJIJLIJ2 = LJJIJLIJ();
            if (commentAtSearchLoadingViewLJJIJLIJ2 != null) {
                commentAtSearchLoadingViewLJJIJLIJ2.setVisibility(8);
            }
        }
    }

    public final void LJJJLZIJ(String keyword, SummonFriendList users, boolean z) {
        TextView textView;
        CommentAtSearchLoadingView commentAtSearchLoadingView;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<SummonFriendItem> recentlyAtItems = users.getRecentlyAtItems();
        if (recentlyAtItems != null) {
            for (SummonFriendItem summonFriendItem : recentlyAtItems) {
                Intrinsics.checkNotNull(summonFriendItem);
                arrayList2.add(C1062910deo.LIZ(summonFriendItem));
            }
        }
        if (!this.e.f && !z && Intrinsics.areEqual(keyword, "") && (!arrayList2.isEmpty())) {
            if (this.G) {
                C1062920dep c1062920dep = new C1062920dep();
                ArrayList arrayList3 = new ArrayList();
                c1062920dep.LIZJ = arrayList3;
                arrayList3.addAll(arrayList2);
                arrayList.add(c1062920dep);
            } else {
                arrayList.addAll(arrayList2);
            }
        }
        List<SummonFriendItem> items = users.getItems();
        if (items != null) {
            for (SummonFriendItem summonFriendItem2 : items) {
                Intrinsics.checkNotNull(summonFriendItem2);
                arrayList.add(C1062910deo.LIZ(summonFriendItem2));
            }
        }
        C1052580dO9 c1052580dO9 = new C1052580dO9("At: showList", null);
        c1052580dO9.LJFF("keyword", keyword);
        c1052580dO9.LJ(Integer.valueOf(arrayList.size()), "users");
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "isAppend");
        C1052230dNa.LIZIZ(c1052580dO9);
        if (!arrayList.isEmpty()) {
            LJJJJIZL();
            IUserActiveViewModel iUserActiveViewModel = this.C;
            if (iUserActiveViewModel != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList4.add(C1918420zuf.LIZIZ(((C1062920dep) it.next()).LIZ()));
                }
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4), UserActiveFetchScene.COMMENT_MENTION_LIST, 0);
            }
        }
        if (z) {
            C1062840deh c1062840deh = this.B;
            if (c1062840deh != null) {
                c1062840deh.addData(arrayList);
            }
        } else {
            C1062840deh c1062840deh2 = this.B;
            if (c1062840deh2 != null) {
                c1062840deh2.setData(arrayList);
            }
            if (arrayList.isEmpty()) {
                dismiss();
            }
        }
        if (CollectionsKt___CollectionsKt.contains(this.K, LJJJJI(true))) {
            C1062840deh c1062840deh3 = this.B;
            if (c1062840deh3 != null) {
                CommentAtSearchLoadingView commentAtSearchLoadingView2 = c1062840deh3.z;
                if (commentAtSearchLoadingView2 != null) {
                    commentAtSearchLoadingView2.setVisibility(8);
                }
                TextView textView2 = c1062840deh3.A;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            }
        } else {
            C1062840deh c1062840deh4 = this.B;
            if (c1062840deh4 != null) {
                CommentAtSearchLoadingView commentAtSearchLoadingView3 = c1062840deh4.z;
                if (commentAtSearchLoadingView3 != null && commentAtSearchLoadingView3.getVisibility() == 8 && (commentAtSearchLoadingView = c1062840deh4.z) != null) {
                    commentAtSearchLoadingView.setVisibility(4);
                }
                TextView textView3 = c1062840deh4.A;
                if (textView3 != null && textView3.getVisibility() == 8 && (textView = c1062840deh4.A) != null) {
                    textView.getVisibility();
                }
            }
        }
        C1062840deh c1062840deh5 = this.B;
        if (c1062840deh5 != null) {
            c1062840deh5.resetLoadMoreState();
        }
        C1062840deh c1062840deh6 = this.B;
        if (c1062840deh6 != null) {
            c1062840deh6.setShowFooter(users.isHasMore());
        }
        LJJJJLL(null, true);
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        MentionEditText.MentionSpan[] mentionText;
        InterfaceC1062900den interfaceC1062900den;
        Set<String> setLIZIZ;
        InterfaceC1062900den interfaceC1062900den2;
        if (!TextUtils.isEmpty(charSequence) && i3 == 0 && !this.v) {
            int i4 = i2 + i;
            CommentMentionEditText commentMentionEditTextLJJIZ = LJJIZ();
            boolean z = false;
            if (commentMentionEditTextLJJIZ != null && (mentionText = commentMentionEditTextLJJIZ.getMentionText()) != null) {
                int length = mentionText.length;
                boolean z2 = false;
                for (int i5 = 0; i5 < length; i5++) {
                    TextExtraStruct textExtraStruct = mentionText[i5].d;
                    if (textExtraStruct != null && i <= textExtraStruct.getStart() && i4 >= textExtraStruct.getEnd() && !TextUtils.isEmpty(mentionText[i5].a)) {
                        String str = mentionText[i5].a;
                        if (str != null && (interfaceC1062900den2 = this.L) != null) {
                            interfaceC1062900den2.LJIIJJI(str, false);
                        }
                        z2 = true;
                    }
                }
                if (z2 && ((interfaceC1062900den = this.L) == null || (setLIZIZ = interfaceC1062900den.LIZIZ()) == null || setLIZIZ.isEmpty())) {
                    ue0();
                }
                z = z2;
            }
            this.x = z;
        }
    }

    @Override // X.InterfaceC1058400dXX
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String clickType;
        if (!((MentionHintHelper) this.f12699J.getValue()).LJ && !this.v && !this.w && !this.x && !TextUtils.isEmpty(charSequence) && i3 > 0 && '@' == String.valueOf(charSequence).charAt((i + i3) - 1) && LJJIJIIJI()) {
            LJJIJIIJIL();
            LJJJLIIL();
            C1055690dTA c1055690dTA = this.e;
            if (!c1055690dTA.h) {
                CommentMobParameters commentMobParameters = c1055690dTA.s;
                if (commentMobParameters != null) {
                    clickType = commentMobParameters.getClickType();
                } else {
                    clickType = null;
                }
                if (!TextUtils.equals(clickType, "click_at_icon") || !TextUtils.equals(this.u, "button")) {
                    return;
                }
            }
            if (TextUtils.isEmpty(this.u)) {
                InterfaceC1055700dTB interfaceC1055700dTB = this.e.E;
                if (interfaceC1055700dTB != null) {
                    interfaceC1055700dTB.LIZJ("input");
                }
                LJJJZ("input");
            } else {
                InterfaceC1055700dTB interfaceC1055700dTB2 = this.e.E;
                if (interfaceC1055700dTB2 != null) {
                    interfaceC1055700dTB2.LIZJ(this.u);
                }
                LJJJZ(this.u);
            }
            this.u = "";
        }
    }
}
