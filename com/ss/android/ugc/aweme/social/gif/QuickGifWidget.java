package com.ss.android.ugc.aweme.social.gif;

import X.C0D2H;
import X.C1060990dbi;
import X.C1061070dbq;
import X.C1300370jpo;
import X.C1E69;
import X.C2263741DcH;
import X.C2263811DcO;
import X.C931240aER;
import X.InterfaceC1066360dkN;
import X.InterfaceC1893780zGv;
import X.InterfaceC2361011HNo;
import X.RunnableC2352681GwR;
import Y.ASListenerS37S0100000_51;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.ext.widget.WidgetLifecycleAwareLazy;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.comment.api.GifEmojiApi;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentQuickGifRecommendInputSearchExperiment;
import com.ss.android.ugc.aweme.comment.experiment.RecommendGifPanelShowConfig;
import com.ss.android.ugc.aweme.comment.experiment.RecommendGifPanelShowConfigSettings;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifReplyCommentStrategy;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.model.GifEmojiResponse;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListViewModel;
import com.ss.android.ugc.aweme.social.gif.QuickGifWidget;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS69S0100100_48;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class QuickGifWidget extends C0D2H implements ViewModelFactoryOwner<C1300370jpo>, TextWatcher {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final CommentMentionEditText a;
    public final InterfaceC1893780zGv b;
    public String c;
    public final Function0<Boolean> d;
    public final Function0<Boolean> e;
    public final View f;
    public final InterfaceC1066360dkN<GifEmoji> g;
    public final C2263811DcO h;
    public final CommentColorMode i;
    public GifScene j;
    public Aweme k;
    public Comment l;

    /* renamed from: m, reason: collision with root package name */
    public final C1E69 f12709m;
    public final C1E69 n;
    public final WidgetLifecycleAwareLazy o;
    public final TransmitHandler p;
    public final RunnableC2352681GwR q;
    public final Lazy r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f12710t;
    public final int u;
    public final ASListenerS37S0100000_51 v;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // X.C0D2H, com.bytedance.widget.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.bytedance.widget.Widget
    public final int getLayoutId() {
        return this.u;
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.Factory() { // from class: X.0jpo
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new GifEmojiListViewModel();
            }
        };
    }

    public final GifEmojiListViewModel LJ() {
        return (GifEmojiListViewModel) this.o.getValue();
    }

    @Override // com.bytedance.widget.Widget
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacks2(this.p, this.q);
    }

    @Override // com.bytedance.widget.Widget
    public final void onPause() {
        super.onPause();
        QmiHandler.removeCallbacks2(this.p, this.q);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickGifWidget.class, "resultLayout", "getResultLayout()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(QuickGifWidget.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0);
        Reflection.property1(propertyReference1Impl2);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.widget.Widget
    public final void onCreate() {
        ALog.d("gif_recommend_panel_show", "widget on create");
        super.onCreate();
        GifEmojiListViewModel gifEmojiListViewModelLJ = LJ();
        String awemeId = this.c;
        gifEmojiListViewModelLJ.getClass();
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        gifEmojiListViewModelLJ.setState(new ALambdaS100S1000000_51(awemeId, 5));
        ListMiddleware<GifEmojiListState, GifEmoji, Payload> listMiddleware = LJ().e;
        JediBaseSingleTypeAdapter jediBaseSingleTypeAdapter = (JediBaseSingleTypeAdapter) this.r.getValue();
        final AFLambdaS411S0000000_51 aFLambdaS411S0000000_51 = AFLambdaS411S0000000_51.get$arr$(116);
        final ALambdaS987S0100000_51 aLambdaS987S0100000_51 = new ALambdaS987S0100000_51(this, 45);
        final ALambdaS987S0100000_51 aLambdaS987S0100000_512 = new ALambdaS987S0100000_51(this, 46);
        ListListener<GifEmoji, IdentitySubscriber> listListener = new ListListener<GifEmoji, IdentitySubscriber>(aFLambdaS411S0000000_51, aLambdaS987S0100000_51, aLambdaS987S0100000_512) { // from class: X.0Dai
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aFLambdaS411S0000000_51;
                this.LIZIZ = aLambdaS987S0100000_51;
                this.LIZJ = aLambdaS987S0100000_512;
            }
        };
        final ALambdaS987S0100000_51 aLambdaS987S0100000_513 = new ALambdaS987S0100000_51(this, 47);
        final AFLambdaS405S0000000_46 aFLambdaS405S0000000_46 = AFLambdaS405S0000000_46.get$arr$(272);
        final AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = AFLambdaS460S0000000_46.get$arr$(11);
        listMiddleware.subscribe(this, jediBaseSingleTypeAdapter, false, getUniqueOnlyGlobal(), listListener, new ListListener<GifEmoji, IdentitySubscriber>(aFLambdaS405S0000000_46, aFLambdaS460S0000000_46, aLambdaS987S0100000_513) { // from class: X.1Aa6
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends GifEmoji>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aFLambdaS405S0000000_46;
                this.LIZIZ = aFLambdaS460S0000000_46;
                this.LIZJ = aLambdaS987S0100000_513;
            }
        }, null, null, null, null);
        CommentMentionEditText commentMentionEditText = this.a;
        if (commentMentionEditText != null) {
            commentMentionEditText.addTextChangedListener(this);
        }
        C1E69 c1e69 = this.n;
        KProperty<?>[] kPropertyArr = w;
        final RecyclerView recyclerView = (RecyclerView) c1e69.LIZ(this, kPropertyArr[1]);
        recyclerView.addItemDecoration(new C931240aER());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 0));
        recyclerView.setAdapter((RecyclerView.Adapter) this.r.getValue());
        recyclerView.addOnScrollListener(this.v);
        if (CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0VpY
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
                    boolean gifWidgetScrollConflictFix;
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    RecommendGifPanelShowConfig recommendGifPanelShowConfig = (RecommendGifPanelShowConfig) RecommendGifPanelShowConfigSettings.LIZIZ.getValue();
                    if (recommendGifPanelShowConfig != null) {
                        gifWidgetScrollConflictFix = recommendGifPanelShowConfig.getGifWidgetScrollConflictFix();
                    } else {
                        gifWidgetScrollConflictFix = true;
                    }
                    if (gifWidgetScrollConflictFix) {
                        if (e.getAction() == 0) {
                            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (e.getAction() == 3 || e.getAction() == 1) {
                            recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    return false;
                }
            });
        }
        this.f12709m.LIZ(this, kPropertyArr[0]).setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060004, this.i));
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        LJI(editable, this.k, this.l);
    }

    public final void LJFF(boolean z) {
        long jCurrentTimeMillis;
        if (z) {
            jCurrentTimeMillis = 8000;
        } else if (this.s <= 0) {
            return;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.s;
        }
        this.s = 0L;
        JediView.DefaultImpls.withState(this, LJ(), new ALambdaS69S0100100_48(this, jCurrentTimeMillis, 7));
    }

    public static void LIZLLL(QuickGifWidget quickGifWidget, boolean z, int i) {
        boolean z2;
        View contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        quickGifWidget.getClass();
        if (!CommentQuickGifRecommendInputSearchExperiment.LIZ() || ((contentView = quickGifWidget.getContentView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.of4)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0)) {
            quickGifWidget.LJFF(z);
            ALog.d("gif_recommend_panel_show", "dismiss quick gif container");
            InterfaceC1066360dkN<GifEmoji> interfaceC1066360dkN = quickGifWidget.g;
            if (interfaceC1066360dkN != null) {
                interfaceC1066360dkN.onDismiss(z2);
            }
            QmiHandler.removeCallbacks2(quickGifWidget.p, quickGifWidget.q);
            View viewLIZ = quickGifWidget.f12709m.LIZ(quickGifWidget, w[0]);
            if (viewLIZ != null) {
                C0D2H.LIZ(viewLIZ);
            }
            C0D2H.LIZ(quickGifWidget.f);
            quickGifWidget.LJ().al1();
            ((List) EmojiGifReplyCommentStrategy.LIZJ.getValue()).clear();
            quickGifWidget.j = GifScene.QUICK_GIF;
            quickGifWidget.s = 0L;
        }
    }

    public final void LJI(Editable editable, Aweme aweme, Comment comment) {
        String string;
        String aid;
        String authorUid;
        String title;
        String desc;
        String uid;
        this.l = comment;
        this.k = aweme;
        if (!this.d.invoke().booleanValue()) {
            ALog.d("gif_recommend_panel_show", "cannot search, dismiss");
            LIZLLL(this, false, 3);
            return;
        }
        this.b.LIZ();
        GifScene scene = GifScene.QUICK_GIF;
        this.j = scene;
        C2263741DcH c2263741DcH = (C2263741DcH) this.r.getValue();
        c2263741DcH.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        c2263741DcH.z = scene;
        if (CommentQuickGifRecommendInputSearchExperiment.LIZ()) {
            if (comment != null) {
                LJ().Zk1("comment_reply");
                GifEmojiListViewModel gifEmojiListViewModelLJ = LJ();
                String cid = comment.getCid();
                if (cid == null) {
                    cid = "";
                }
                gifEmojiListViewModelLJ.getClass();
                gifEmojiListViewModelLJ.withState(new ALambdaS175S1100000_51(cid, gifEmojiListViewModelLJ, 11));
                GifEmojiListViewModel gifEmojiListViewModelLJ2 = LJ();
                User user = comment.getUser();
                if (user == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                gifEmojiListViewModelLJ2.getClass();
                gifEmojiListViewModelLJ2.withState(new ALambdaS175S1100000_51(uid, gifEmojiListViewModelLJ2, 13));
                GifEmojiListViewModel gifEmojiListViewModelLJ3 = LJ();
                String text = comment.getText();
                if (text == null) {
                    text = "";
                }
                gifEmojiListViewModelLJ3.getClass();
                gifEmojiListViewModelLJ3.withState(new ALambdaS175S1100000_51(text, gifEmojiListViewModelLJ3, 12));
            } else {
                LJ().Zk1("comment_aweme");
            }
            GifEmojiListViewModel gifEmojiListViewModelLJ4 = LJ();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            gifEmojiListViewModelLJ4.getClass();
            gifEmojiListViewModelLJ4.setState(new ALambdaS100S1000000_51(aid, 5));
            GifEmojiListViewModel gifEmojiListViewModelLJ5 = LJ();
            if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                authorUid = "";
            }
            gifEmojiListViewModelLJ5.getClass();
            gifEmojiListViewModelLJ5.withState(new ALambdaS175S1100000_51(authorUid, gifEmojiListViewModelLJ5, 10));
            GifEmojiListViewModel gifEmojiListViewModelLJ6 = LJ();
            if (aweme == null || (title = aweme.getTitle()) == null) {
                title = "";
            }
            gifEmojiListViewModelLJ6.getClass();
            gifEmojiListViewModelLJ6.withState(new ALambdaS175S1100000_51(title, gifEmojiListViewModelLJ6, 9));
            GifEmojiListViewModel gifEmojiListViewModelLJ7 = LJ();
            if (aweme == null || (desc = aweme.getDesc()) == null) {
                desc = "";
            }
            gifEmojiListViewModelLJ7.getClass();
            gifEmojiListViewModelLJ7.withState(new ALambdaS175S1100000_51(desc, gifEmojiListViewModelLJ7, 8));
            GifEmojiListViewModel gifEmojiListViewModelLJ8 = LJ();
            InterfaceC2361011HNo interfaceC2361011HNo = new InterfaceC2361011HNo() { // from class: X.1HNm
                @Override // X.InterfaceC2361011HNo
                public final Observable<GifEmojiResponse> LIZ(C2360981HNl param) {
                    int i;
                    Intrinsics.checkNotNullParameter(param, "param");
                    User curUser = AccountProxyService.userService().getCurUser();
                    GifEmojiApi.LIZ.getClass();
                    GifEmojiApi value = GifEmojiApi.Companion.LIZIZ.getValue();
                    String str = param.LIZ;
                    int i2 = param.LIZIZ;
                    String str2 = param.LIZLLL;
                    String str3 = param.LIZJ;
                    String str4 = param.LJFF;
                    String str5 = param.LJI;
                    String str6 = param.LJII;
                    String str7 = param.LJIIJJI;
                    String str8 = param.LJIIL;
                    String str9 = param.LJIILIIL;
                    int gender = 0;
                    if (curUser != null) {
                        i = curUser.recommendAgeStage;
                        gender = curUser.getGender();
                    } else {
                        i = 0;
                    }
                    return value.searchGifEmoji(str, i2, str2, str3, str3, str4, str5, str6, str7, str8, str9, i, gender);
                }
            };
            gifEmojiListViewModelLJ8.getClass();
            gifEmojiListViewModelLJ8.withState(new ALambdaS523S0200000_51(interfaceC2361011HNo, gifEmojiListViewModelLJ8, 50));
        } else {
            LJ().Zk1("comment_fpage");
        }
        C2263811DcO c2263811DcO = this.h;
        String uid2 = null;
        if (c2263811DcO != null) {
            if (editable != null) {
                string = editable.toString();
            } else {
                string = null;
            }
            c2263811DcO.LIZLLL = string;
        }
        if (comment != null) {
            C2263811DcO c2263811DcO2 = this.h;
            if (c2263811DcO2 != null) {
                c2263811DcO2.LIZIZ = comment.getCid();
            }
            C2263811DcO c2263811DcO3 = this.h;
            if (c2263811DcO3 != null) {
                User user2 = comment.getUser();
                if (user2 != null) {
                    uid2 = user2.getUid();
                }
                c2263811DcO3.LIZJ = uid2;
            }
        } else {
            C2263811DcO c2263811DcO4 = this.h;
            if (c2263811DcO4 != null) {
                c2263811DcO4.LIZIZ = "";
                c2263811DcO4.LIZJ = "";
            }
        }
        ((C2263741DcH) this.r.getValue()).D = this.h;
        GifEmojiListViewModel gifEmojiListViewModelLJ9 = LJ();
        gifEmojiListViewModelLJ9.getClass();
        gifEmojiListViewModelLJ9.withState(new ALambdaS523S0200000_51(editable, gifEmojiListViewModelLJ9, 49));
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.1GwR] */
    public QuickGifWidget(CommentMentionEditText commentMentionEditText, C1060990dbi gifEmojiActionListener, String awemeId, Function0 checkIfAvailable, Function0 checkReplyRecommendIfAvailable, View quickGifLayout, C1061070dbq c1061070dbq, C2263811DcO c2263811DcO, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(gifEmojiActionListener, "gifEmojiActionListener");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(checkIfAvailable, "checkIfAvailable");
        Intrinsics.checkNotNullParameter(checkReplyRecommendIfAvailable, "checkReplyRecommendIfAvailable");
        Intrinsics.checkNotNullParameter(quickGifLayout, "quickGifLayout");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.a = commentMentionEditText;
        this.b = gifEmojiActionListener;
        this.c = awemeId;
        this.d = checkIfAvailable;
        this.e = checkReplyRecommendIfAvailable;
        this.f = quickGifLayout;
        this.g = c1061070dbq;
        this.h = c2263811DcO;
        this.i = colorMode;
        this.j = GifScene.QUICK_GIF;
        this.f12709m = new C1E69(R.id.of4);
        this.n = new C1E69(R.id.vp__res_0x7f0a8e5a);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GifEmojiListViewModel.class);
        ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(this, orCreateKotlinClass, 211);
        this.o = new WidgetLifecycleAwareLazy(this, aLambdaS532S0200000_7, new ALambdaS128S0400000_7(this, aLambdaS532S0200000_7, orCreateKotlinClass, AFLambdaS411S0000000_51.get$arr$(117), 41));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QuickGifWidget_<init>_mainHandler");
        this.p = transmitHandler;
        this.q = new Runnable() { // from class: X.1GwR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALog.d("gif_recommend_panel_show", "dismiss runnable");
                QuickGifWidget.LIZLLL(this.a, true, 2);
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS882S0100000_51(this, 329));
        this.f12710t = "";
        this.u = R.layout.__res_0x7f0d0481;
        this.v = new ASListenerS37S0100000_51(this, 8);
    }
}
