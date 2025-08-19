package com.ss.android.ugc.aweme.dsp.publish;

import X.C1315180kDh;
import X.C1363370lTQ;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194421Anl;
import X.C2194581Ao1;
import X.C2194641Ao7;
import X.C2194711AoE;
import X.C2194721AoF;
import X.C2194981Aof;
import X.C2195581Apd;
import X.C508970Jqu;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC2199061AvF;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS66S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.dsp.publish.LunaMusicAnchorSelectViewModel;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class PublishLunaMusicAnchorSelectFragment extends MDBaseFragment implements InterfaceC2199061AvF, InterfaceC1017920cUF {
    public static final /* synthetic */ int y = 0;
    public ImageView n;
    public EditText o;
    public ImageView p;
    public RecyclerView q;
    public ConstraintLayout r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public MDErrorView f9648t;
    public final C2194641Ao7 u;
    public C2194421Anl v;
    public boolean w;
    public Companion.PageStatus x;

    public PublishLunaMusicAnchorSelectFragment() {
        this(0);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/publish/PublishLunaMusicAnchorSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PublishLunaMusicAnchorSelectFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2417;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class LoadMoreStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ LoadMoreStatus[] $VALUES;
            public static final LoadMoreStatus ERROR;
            public static final LoadMoreStatus FINISH;
            public static final LoadMoreStatus LOADING;

            public static EnumEntries<LoadMoreStatus> getEntries() {
                return $ENTRIES;
            }

            public static LoadMoreStatus[] values() {
                return (LoadMoreStatus[]) $VALUES.clone();
            }

            static {
                LoadMoreStatus loadMoreStatus = new LoadMoreStatus("LOADING", 0);
                LOADING = loadMoreStatus;
                LoadMoreStatus loadMoreStatus2 = new LoadMoreStatus("FINISH", 1);
                FINISH = loadMoreStatus2;
                LoadMoreStatus loadMoreStatus3 = new LoadMoreStatus("ERROR", 2);
                ERROR = loadMoreStatus3;
                LoadMoreStatus[] loadMoreStatusArr = {loadMoreStatus, loadMoreStatus2, loadMoreStatus3};
                $VALUES = loadMoreStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStatusArr);
            }

            public static LoadMoreStatus valueOf(String str) {
                return (LoadMoreStatus) Enum.valueOf(LoadMoreStatus.class, str);
            }

            public LoadMoreStatus(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class PageStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ PageStatus[] $VALUES;
            public static final PageStatus ERROR;
            public static final PageStatus LOADING;
            public static final PageStatus RECOMMAND;
            public static final PageStatus RECOMMAND_EMPTY;
            public static final PageStatus SEARCH;
            public static final PageStatus SEARCH_EMPTY;

            public static EnumEntries<PageStatus> getEntries() {
                return $ENTRIES;
            }

            public static PageStatus[] values() {
                return (PageStatus[]) $VALUES.clone();
            }

            static {
                PageStatus pageStatus = new PageStatus("LOADING", 0);
                LOADING = pageStatus;
                PageStatus pageStatus2 = new PageStatus("RECOMMAND", 1);
                RECOMMAND = pageStatus2;
                PageStatus pageStatus3 = new PageStatus("SEARCH", 2);
                SEARCH = pageStatus3;
                PageStatus pageStatus4 = new PageStatus("RECOMMAND_EMPTY", 3);
                RECOMMAND_EMPTY = pageStatus4;
                PageStatus pageStatus5 = new PageStatus("SEARCH_EMPTY", 4);
                SEARCH_EMPTY = pageStatus5;
                PageStatus pageStatus6 = new PageStatus("ERROR", 5);
                ERROR = pageStatus6;
                PageStatus[] pageStatusArr = {pageStatus, pageStatus2, pageStatus3, pageStatus4, pageStatus5, pageStatus6};
                $VALUES = pageStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(pageStatusArr);
            }

            public static PageStatus valueOf(String str) {
                return (PageStatus) Enum.valueOf(PageStatus.class, str);
            }

            public PageStatus(String str, int i) {
            }
        }
    }

    public final LunaMusicAnchorSelectViewModel HV() {
        C1363370lTQ c1363370lTQ = this.f;
        if (c1363370lTQ instanceof LunaMusicAnchorSelectViewModel) {
            return (LunaMusicAnchorSelectViewModel) c1363370lTQ;
        }
        return null;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        C2194711AoE c2194711AoE;
        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = HV();
        if (lunaMusicAnchorSelectViewModelHV == null || (c2194711AoE = lunaMusicAnchorSelectViewModelHV.f9647t) == null || !c2194711AoE.LJFF) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV;
        if (this.x == Companion.PageStatus.SEARCH && hasMore() && (lunaMusicAnchorSelectViewModelHV = HV()) != null) {
            lunaMusicAnchorSelectViewModelHV.Zk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        String string;
        ViewModel viewModel = ViewModelProviders.of(this).get((Class<ViewModel>) LunaMusicAnchorSelectViewModel.class);
        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModel = (LunaMusicAnchorSelectViewModel) viewModel;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("music_id");
        } else {
            string = null;
        }
        lunaMusicAnchorSelectViewModel.v = string;
        return (C1363370lTQ) viewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        DspPlaylist dspPlaylistLJIILIIL;
        super.onDetach();
        C2194421Anl c2194421Anl = this.v;
        if (c2194421Anl != null) {
            c2194421Anl.stop(null);
        }
        C2194421Anl c2194421Anl2 = this.v;
        if (c2194421Anl2 != null && (dspPlaylistLJIILIIL = c2194421Anl2.LJIILIIL()) != null) {
            dspPlaylistLJIILIIL.LIZ(-1);
        }
        C2194421Anl c2194421Anl3 = this.v;
        if (c2194421Anl3 != null) {
            c2194421Anl3.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = HV();
        if (lunaMusicAnchorSelectViewModelHV == null) {
            return;
        }
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.d, new ALambdaS930S0100000_46(this, 375));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.f, new ALambdaS930S0100000_46(this, 376));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.l, new ALambdaS913S0100000_29(this, 299));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.n, new ALambdaS930S0100000_46(this, 377));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.h, new ALambdaS930S0100000_46(this, 378));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.j, new ALambdaS930S0100000_46(this, 379));
        C508970Jqu.LIZ(this, lunaMusicAnchorSelectViewModelHV.p, new ALambdaS930S0100000_46(this, 380));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PublishLunaMusicAnchorSelectFragment(int i) {
        Page.Companion.getClass();
        Page page = Page.Null;
        Intrinsics.checkNotNullParameter(page, "page");
        super(page);
        this.u = new C2194641Ao7(this);
        this.x = Companion.PageStatus.LOADING;
    }

    public final void GV(boolean z) {
        if (z) {
            this.u.o = new InterfaceC1512505pI() { // from class: X.1Aoz
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = this.a.HV();
                    if (lunaMusicAnchorSelectViewModelHV != null) {
                        lunaMusicAnchorSelectViewModelHV.Zk1();
                    }
                }
            };
        } else {
            this.u.o = null;
        }
    }

    public static C2194981Aof JV(C2194581Ao1 c2194581Ao1) {
        String songName = c2194581Ao1.getSongName();
        String id = c2194581Ao1.getId();
        String artistName = c2194581Ao1.getArtistName();
        long duration = c2194581Ao1.getDuration();
        return new C2194981Aof(0, songName, artistName, Long.valueOf(duration), c2194581Ao1.getCoverUrl(), id, c2194581Ao1, 1);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        MDPageKey mDPageKey;
        C2194421Anl c2194421Anl;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        PageContext pageContext = this.e;
        if (pageContext != null && (mDPageKey = pageContext.b) != null) {
            C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
            if (c2191221AibLIZLLL != null) {
                c2194421Anl = c2191221AibLIZLLL.LIZLLL;
            } else {
                c2194421Anl = null;
            }
            this.v = c2194421Anl;
            if (c2194421Anl != null) {
                c2194421Anl.LJIJ(this);
            }
        }
    }

    public final void IV(Companion.PageStatus pageStatus) {
        if (this.x != pageStatus) {
            if (pageStatus != Companion.PageStatus.LOADING) {
                this.w = false;
            }
            C2194421Anl c2194421Anl = this.v;
            if (c2194421Anl != null) {
                c2194421Anl.stop(null);
            }
            switch (C2194721AoF.LIZ[pageStatus.ordinal()]) {
                case 1:
                    ConstraintLayout constraintLayout = this.r;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                    MDErrorView mDErrorView = this.f9648t;
                    if (mDErrorView != null) {
                        mDErrorView.setVisibility(8);
                    }
                    RecyclerView recyclerView = this.q;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                    this.u.setShowFooter(false);
                    this.u.LLLLZLL();
                    break;
                case 2:
                    RecyclerView recyclerView2 = this.q;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout2 = this.r;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    MDErrorView mDErrorView2 = this.f9648t;
                    if (mDErrorView2 != null) {
                        mDErrorView2.setVisibility(0);
                        break;
                    }
                    break;
                case 3:
                case 4:
                    if (pageStatus == Companion.PageStatus.RECOMMAND_EMPTY) {
                        RecyclerView recyclerView3 = this.q;
                        if (recyclerView3 != null) {
                            recyclerView3.setVisibility(0);
                        }
                        this.u.setData(CollectionsKt__CollectionsJVMKt.listOf(new C2194981Aof(2, null, null, null, null, null, null, 126)));
                        DuxTextView duxTextView = this.s;
                        if (duxTextView != null) {
                            duxTextView.setText(getResources().getString(R.string.__res_0x7f115763));
                        }
                    } else {
                        RecyclerView recyclerView4 = this.q;
                        if (recyclerView4 != null) {
                            recyclerView4.setVisibility(8);
                        }
                        DuxTextView duxTextView2 = this.s;
                        if (duxTextView2 != null) {
                            duxTextView2.setText(getResources().getString(R.string.__res_0x7f116336));
                        }
                    }
                    MDErrorView mDErrorView3 = this.f9648t;
                    if (mDErrorView3 != null) {
                        mDErrorView3.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = this.r;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(0);
                        break;
                    }
                    break;
                case 5:
                case 6:
                    ConstraintLayout constraintLayout4 = this.r;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setVisibility(8);
                    }
                    MDErrorView mDErrorView4 = this.f9648t;
                    if (mDErrorView4 != null) {
                        mDErrorView4.setVisibility(8);
                    }
                    RecyclerView recyclerView5 = this.q;
                    if (recyclerView5 != null) {
                        recyclerView5.setVisibility(0);
                        break;
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        this.x = pageStatus;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_w_res_0x7f0a58fc);
        this.o = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxs);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckn);
        this.q = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wop);
        this.r = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqb);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2oh_res_0x7f0aba55);
        this.f9648t = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmt);
        this.w = true;
        C1315180kDh.LIZIZ(this.q, this, 10, true);
        ImageView imageView = this.n;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 461));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(50);
        }
        EditText editText = this.o;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0lNw
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    PublishLunaMusicAnchorSelectFragment publishLunaMusicAnchorSelectFragment = this.a;
                    String strValueOf = String.valueOf(editable);
                    publishLunaMusicAnchorSelectFragment.getClass();
                    if (!TextUtils.isEmpty(strValueOf)) {
                        strValueOf = StringsKt__StringsKt.trim((CharSequence) strValueOf).toString();
                    }
                    if (TextUtils.isEmpty(strValueOf)) {
                        ImageView imageView2 = publishLunaMusicAnchorSelectFragment.p;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = publishLunaMusicAnchorSelectFragment.HV();
                        if (lunaMusicAnchorSelectViewModelHV != null) {
                            lunaMusicAnchorSelectViewModelHV.Yk1();
                            return;
                        }
                        return;
                    }
                    ImageView imageView3 = publishLunaMusicAnchorSelectFragment.p;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV2 = publishLunaMusicAnchorSelectFragment.HV();
                    if (lunaMusicAnchorSelectViewModelHV2 == null) {
                        return;
                    }
                    lunaMusicAnchorSelectViewModelHV2.al1(300L, strValueOf);
                }
            });
        }
        EditText editText2 = this.o;
        if (editText2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText2, new ATListenerS635S0100000_29(this, 5));
        }
        EditText editText3 = this.o;
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0lNv
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    EditText editText4;
                    Editable text;
                    if (!NoDoubleClickUtils.isDoubleClick(textView) && i == 3 && (editText4 = this.a.o) != null && (text = editText4.getText()) != null) {
                        PublishLunaMusicAnchorSelectFragment publishLunaMusicAnchorSelectFragment = this.a;
                        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = publishLunaMusicAnchorSelectFragment.HV();
                        if (lunaMusicAnchorSelectViewModelHV != null) {
                            String string = text.toString();
                            if (!TextUtils.isEmpty(string)) {
                                string = StringsKt__StringsKt.trim((CharSequence) string).toString();
                            }
                            lunaMusicAnchorSelectViewModelHV.al1(1L, string);
                        }
                        EditText editText5 = publishLunaMusicAnchorSelectFragment.o;
                        if (editText5 != null) {
                            editText5.setCursorVisible(false);
                        }
                        KeyboardUtils.dismissKeyboard(publishLunaMusicAnchorSelectFragment.o);
                        return true;
                    }
                    return true;
                }
            });
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(imageView2, this, 460));
        }
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getContext());
            wrapLinearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.u);
        }
        RecyclerView recyclerView3 = this.q;
        if (recyclerView3 != null) {
            recyclerView3.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0lYa
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getActionMasked() == 0) {
                        PublishLunaMusicAnchorSelectFragment publishLunaMusicAnchorSelectFragment = this.a;
                        EditText editText4 = publishLunaMusicAnchorSelectFragment.o;
                        if (editText4 != null) {
                            editText4.setCursorVisible(false);
                        }
                        KeyboardUtils.dismissKeyboard(publishLunaMusicAnchorSelectFragment.o);
                    }
                    return false;
                }
            });
        }
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS635S0100000_29(this, 6));
        }
        MDErrorView mDErrorView = this.f9648t;
        if (mDErrorView != null) {
            mDErrorView.setRetryClickListener(new ACListenerS66S0100000_29(this, 27));
        }
        this.u.LLLLZLL();
        LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = HV();
        if (lunaMusicAnchorSelectViewModelHV != null) {
            lunaMusicAnchorSelectViewModelHV.Yk1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    @Override // X.InterfaceC2199061AvF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState r13) {
        /*
            r12 = this;
            java.lang.String r0 = "currentState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_START
            r8 = 0
            r7 = 1
            if (r13 == r0) goto L8f
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_PLAYING
            if (r13 == r0) goto L8f
            r11 = 0
        L10:
            X.1Anl r0 = r12.v
            r6 = 0
            if (r0 == 0) goto L8d
            X.1Ao1 r0 = r0.getCurrent()
        L19:
            X.1Ao7 r5 = r12.u
            if (r0 == 0) goto L8b
            java.lang.String r4 = r0.getId()
        L21:
            java.lang.String r0 = r5.z
            if (r0 != 0) goto L28
            if (r11 != 0) goto L28
        L27:
            return
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L31
            if (r11 == 0) goto L31
            return
        L31:
            java.util.List<T> r1 = r5.mItems
            java.lang.String r0 = "mItems"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r10 = r1.iterator()
            r9 = 0
        L3d:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r3 = r10.next()
            int r2 = r9 + 1
            if (r9 >= 0) goto L4e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4e:
            X.1Aof r3 = (X.C2194981Aof) r3
            java.lang.String r1 = r3.LJFF
            if (r1 == 0) goto L61
            if (r11 == 0) goto L6f
            java.lang.String r0 = r5.z
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
            r5.LLLLZIL(r9, r8)
        L61:
            r9 = r2
            goto L3d
        L63:
            java.lang.String r0 = r3.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L6f
            r5.LLLLZIL(r9, r7)
            goto L61
        L6f:
            java.lang.String r0 = r3.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L61
            r5.LLLLZIL(r9, r8)
            goto L61
        L7b:
            if (r11 == 0) goto L80
            r5.z = r4
            return
        L80:
            java.lang.String r0 = r5.z
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L27
            r5.z = r6
            return
        L8b:
            r4 = r6
            goto L21
        L8d:
            r0 = r6
            goto L19
        L8f:
            r11 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment.onPlaybackStateChanged(com.ss.android.ugc.aweme.player.player.PlaybackState):void");
    }
}
