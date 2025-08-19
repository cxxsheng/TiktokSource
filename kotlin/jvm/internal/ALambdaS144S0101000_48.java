package kotlin.jvm.internal;

import X.C0GKK;
import X.C1234190i74;
import X.C159X;
import X.C15AV;
import X.C1DNW;
import X.C1DTC;
import X.C1DTJ;
import X.C2241541ChZ;
import X.C2241561Chb;
import X.C2246341CpJ;
import X.C2260281DSd;
import X.C2260291DSe;
import X.C2260501DSz;
import X.C280560AsN;
import X.C821320W3r;
import X.DialogInterfaceOnClickListenerC2260341DSj;
import X.DialogInterfaceOnClickListenerC2260351DSk;
import X.InterfaceC1659530tB6;
import X.InterfaceC2260321DSh;
import X.InterfaceC2260471DSw;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS538S0100000_9;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStore;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecentMusicListView;
import com.ss.android.ugc.aweme.music.uipack.utils.RecentMusicHelper;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserSearchAdapter;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeTagFilterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes44.dex */
public class ALambdaS144S0101000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        CoSearchUser coSearchUser = (CoSearchUser) obj;
        Function2<CoSearchUser, Integer, Unit> function2 = ((CoCreateUserSearchAdapter) aLambdaS144S0101000_48.l0).A;
        if (function2 != null) {
            function2.invoke(coSearchUser, Integer.valueOf(aLambdaS144S0101000_48.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        Throwable th = (Throwable) obj;
        DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog = (DuetAndDownloadPermissionDialog) aLambdaS144S0101000_48.l0;
        Intrinsics.checkNotNull(th);
        duetAndDownloadPermissionDialog.changeDownloadRequestError(th, aLambdaS144S0101000_48.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        String str = (String) obj;
        ICastService iCastService = CastDataHelper.LIZ;
        Intrinsics.checkNotNull(str);
        CastDataHelper.LJFF(aLambdaS144S0101000_48.i1, str, (Map) aLambdaS144S0101000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        CoSearchUser coSearchUser = (CoSearchUser) obj;
        Function2<CoSearchUser, Integer, Unit> function2 = ((CoCreateUserSearchAdapter) aLambdaS144S0101000_48.l0).A;
        if (function2 != null) {
            function2.invoke(coSearchUser, Integer.valueOf(aLambdaS144S0101000_48.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        CoSearchUser coSearchUser = (CoSearchUser) obj;
        Function2<CoSearchUser, Integer, Unit> function2 = ((CoCreateUserSearchAdapter) aLambdaS144S0101000_48.l0).A;
        if (function2 != null) {
            function2.invoke(coSearchUser, Integer.valueOf(aLambdaS144S0101000_48.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        CoSearchUser coSearchUser = (CoSearchUser) obj;
        Function2<CoSearchUser, Integer, Unit> function2 = ((CoCreateUserSearchAdapter) aLambdaS144S0101000_48.l0).A;
        if (function2 != null) {
            function2.invoke(coSearchUser, Integer.valueOf(aLambdaS144S0101000_48.i1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        MglFeedCardConfig getConfig = (MglFeedCardConfig) obj;
        Intrinsics.checkNotNullParameter(getConfig, "$this$getConfig");
        ((Ref.IntRef) aLambdaS144S0101000_48.l0).element = getConfig.getShowConfig().getShowPage();
        InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
        MglFeedCardStore.LJ = Math.min(aLambdaS144S0101000_48.i1, getConfig.getShowConfig().getShowNum());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        CheckResult it = (CheckResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPass()) {
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImLog_Push add assemble im message list success, cid=");
            sb.append(((Message) aLambdaS144S0101000_48.l0).getConversationId());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            STFinishNoticeHelper.b.add(new C2246341CpJ((Message) aLambdaS144S0101000_48.l0, aLambdaS144S0101000_48.i1));
        } else {
            IMModuleTag iMModuleTag2 = IMModuleTag.INNER_PUSH;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImLog_Push add assemble im message list failed for: ");
            sb2.append(it);
            sb2.append(", cid=");
            sb2.append(((Message) aLambdaS144S0101000_48.l0).getConversationId());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        Exception exc;
        Exception exc2;
        Throwable th = (Throwable) obj;
        ((DuetAndDownloadPermissionDialog) aLambdaS144S0101000_48.l0).showToast(R.string.__res_0x7f116bd8);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = th instanceof Exception;
        Exception exc3 = null;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        } else {
            exc2 = null;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            exc3 = (Exception) th;
        }
        linkedHashMap.put("log_id", privacyPermissionService.LJJI(exc3));
        int i = aLambdaS144S0101000_48.i1;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_published_permission_change_result", 0, "duet");
        c821320W3r.LIZLLL = i;
        c821320W3r.LJ = iLJJIIZI;
        c821320W3r.LJFF = strLJJIJ;
        c821320W3r.LJI = linkedHashMap;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        C159X c159x;
        MutableLiveData<?> mutableLiveData;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        MutableLiveData<?> mutableLiveData2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        C15AV state = (C15AV) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        List<C159X> list = state.LIZ;
        if (list != null && (c159x = (C159X) CollectionsKt___CollectionsKt.getOrNull(list, aLambdaS144S0101000_48.i1)) != null) {
            NoticeTagFilterVM noticeTagFilterVMT = ((NoticeTagFilterPresenter) aLambdaS144S0101000_48.l0).T();
            int i = aLambdaS144S0101000_48.i1;
            noticeTagFilterVMT.getClass();
            C159X c159x2 = noticeTagFilterVMT.e;
            if (c159x2 != null) {
                noticeTagFilterVMT.e = c159x;
                if (c159x2.LIZJ != c159x.LIZJ) {
                    noticeTagFilterVMT.f = true;
                    noticeTagFilterVMT.gl1(c159x);
                }
                c159x.LIZJ(true);
                C2241541ChZ c2241541ChZ = new C2241541ChZ(c159x2.LIZJ, c159x.LIZJ);
                String qualifiedName = Reflection.getOrCreateKotlinClass(C2241541ChZ.class).getQualifiedName();
                if (qualifiedName != null) {
                    ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeTagFilterVMT.Zk1();
                    MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk1.get(qualifiedName);
                    if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                        mutableLiveData3 = mutableLiveDataPutIfAbsent2;
                    }
                    if ((mutableLiveData3 instanceof MutableLiveData) && (mutableLiveData2 = mutableLiveData3) != null) {
                        C280560AsN.LIZIZ(mutableLiveData2, c2241541ChZ);
                    }
                }
                C2241561Chb c2241561Chb = new C2241561Chb(i);
                String qualifiedName2 = Reflection.getOrCreateKotlinClass(C2241561Chb.class).getQualifiedName();
                if (qualifiedName2 != null) {
                    ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = noticeTagFilterVMT.Zk1();
                    MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk12.get(qualifiedName2);
                    if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk12.putIfAbsent(qualifiedName2, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                        mutableLiveData4 = mutableLiveDataPutIfAbsent;
                    }
                    if ((mutableLiveData4 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData4) != null) {
                        C280560AsN.LIZIZ(mutableLiveData, c2241561Chb);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        Music music;
        String mid;
        String str;
        ((Number) obj).intValue();
        C1DTJ adapter = ((RecentMusicListView) aLambdaS144S0101000_48.l0).getAdapter();
        if (adapter != null) {
            int i = aLambdaS144S0101000_48.i1;
            RecentMusicListView recentMusicListView = (RecentMusicListView) aLambdaS144S0101000_48.l0;
            MusicBuzModel musicBuzModelLLLLLLJ = adapter.LLLLLLJ(i);
            if (musicBuzModelLLLLLLJ != null && (music = musicBuzModelLLLLLLJ.getMusic()) != null && (mid = music.getMid()) != null) {
                RecentMusicHelper recentMusicHelper = adapter.u;
                recentMusicHelper.getClass();
                if (recentMusicHelper.LIZIZ.LIZIZ(mid)) {
                    recentMusicHelper.LIZ--;
                }
                int iLLLLLL = adapter.LLLLLL(mid);
                if (iLLLLLL > -1) {
                    List<T> list = adapter.i;
                    if (list != 0) {
                        list.remove(iLLLLLL);
                    }
                    adapter.notifyItemRemoved(iLLLLLL);
                    int i2 = adapter.q;
                    if (iLLLLLL == i2) {
                        C1DTC musicContentViewListener = recentMusicListView.getMusicContentViewListener();
                        if (musicContentViewListener != null) {
                            musicContentViewListener.LJFF(0);
                        }
                        InterfaceC2260471DSw mOnMusicPanelListClickListener = recentMusicListView.getMOnMusicPanelListClickListener();
                        if (mOnMusicPanelListClickListener != null) {
                            if (recentMusicListView.getCurrentMusicSelectTab() == 0) {
                                str = "recommend";
                            } else {
                                str = "recommend_favourite";
                            }
                            mOnMusicPanelListClickListener.LJIJJ(null, str, false, false, false);
                        }
                        recentMusicListView.setCurrentSelectMusic(null);
                        C1DTC musicContentViewListener2 = recentMusicListView.getMusicContentViewListener();
                        if (musicContentViewListener2 != null) {
                            musicContentViewListener2.LJII(0);
                        }
                        InterfaceC2260471DSw mOnMusicPanelListClickListener2 = recentMusicListView.getMOnMusicPanelListClickListener();
                        if (mOnMusicPanelListClickListener2 != null) {
                            mOnMusicPanelListClickListener2.LJIIL(-1, null, null);
                        }
                    } else if (iLLLLLL < i2) {
                        int i3 = i2 - 1;
                        adapter.q = i3;
                        adapter.LLLLLLL(i3, false);
                    }
                }
                List<T> list2 = adapter.i;
                if (list2 == 0 || list2.size() == 0) {
                    RecyclerView mRvwMusicContainer = recentMusicListView.getMRvwMusicContainer();
                    if (mRvwMusicContainer != null) {
                        mRvwMusicContainer.setVisibility(4);
                    }
                    ViewGroup viewGroup = recentMusicListView.D;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    RecyclerView mRvwMusicContainer2 = recentMusicListView.getMRvwMusicContainer();
                    if (mRvwMusicContainer2 != null) {
                        mRvwMusicContainer2.setNestedScrollingEnabled(false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, android.view.View] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS144S0101000_48 aLambdaS144S0101000_48, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C2260501DSz c2260501DSz = null;
        if (iIntValue != 1) {
            if (iIntValue == 3) {
                final ImportMediaListView importMediaListView = (ImportMediaListView) aLambdaS144S0101000_48.l0;
                final int i = aLambdaS144S0101000_48.i1;
                C2260501DSz c2260501DSz2 = importMediaListView.g;
                if (c2260501DSz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c2260501DSz2 = null;
                }
                final MusicBuzModel musicBuzModelLLLLL = c2260501DSz2.LLLLL(i);
                if (musicBuzModelLLLLL != null) {
                    C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
                    MusicEditMobParams musicEditMobParams = importMediaListView.f11407t;
                    c1dnwLJFF.LJJIJIIJIL(musicEditMobParams.LIZJ, musicEditMobParams.LJ.invoke(), importMediaListView.f11407t.LIZ, "change_name");
                    importMediaListView.LJ(musicBuzModelLLLLL);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final View viewInflate = LayoutInflater.from(importMediaListView.getContext()).inflate(R.layout.__res_0x7f0d0bab, (ViewGroup) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -2));
                    objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hx9);
                    final ImageButton imageButton = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btn_clear);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(objectRef, 3232));
                    TextView textView = (TextView) objectRef.element;
                    if (textView != null) {
                        textView.addTextChangedListener(new TextWatcher() { // from class: X.0Bpc
                            @Override // android.text.TextWatcher
                            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                            }

                            @Override // android.text.TextWatcher
                            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                            }

                            @Override // android.text.TextWatcher
                            public final void afterTextChanged(Editable editable) {
                                if (TextUtils.isEmpty(editable)) {
                                    ImageButton imageButton2 = imageButton;
                                    if (imageButton2 != null) {
                                        imageButton2.setVisibility(4);
                                        return;
                                    }
                                    return;
                                }
                                ImageButton imageButton3 = imageButton;
                                if (imageButton3 == null) {
                                    return;
                                }
                                imageButton3.setVisibility(0);
                            }
                        });
                    }
                    Context context = importMediaListView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C0GKK c0gkk = new C0GKK();
                    c0gkk.LIZ.LIZIZ = "重命名";
                    InterfaceC2260321DSh interfaceC2260321DSh = new InterfaceC2260321DSh() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doRename$1$1
                        @Override // X.InterfaceC2260321DSh
                        public final void LIZ(Dialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                        }

                        @Override // X.InterfaceC2260321DSh
                        public final void LIZIZ(Context context2, FrameLayout parentView) {
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(parentView, "parentView");
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                            ViewGroup.LayoutParams layoutParams2 = parentView.getLayoutParams();
                            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                marginLayoutParams.setMargins((int) DuxUnitExtensionKt.dp2px(20.0f), (int) DuxUnitExtensionKt.dp2px(12.0f), (int) DuxUnitExtensionKt.dp2px(20.0f), 0);
                            }
                            ThreadExtensionKt.LIZLLL(100L, new ALambdaS533S0200000_8((Ref.ObjectRef) objectRef, (Ref.ObjectRef<EditText>) importMediaListView, (ImportMediaListView) 55));
                            parentView.addView(viewInflate, layoutParams);
                        }
                    };
                    C2260291DSe c2260291DSe = c0gkk.LIZ;
                    c2260291DSe.LJIILIIL = interfaceC2260321DSh;
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doRename$1$2

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doRename$1$2$2", f = "ImportMediaListView.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doRename$1$2$2, reason: invalid class name */
                        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ MusicBuzModel $musicItem;
                            public final /* synthetic */ Ref.ObjectRef<String> $newName;
                            public final /* synthetic */ int $position;
                            public int label;
                            public final /* synthetic */ ImportMediaListView this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(ImportMediaListView importMediaListView, int i, MusicBuzModel musicBuzModel, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass2> continuation) {
                                super(2, continuation);
                                this.this$0 = importMediaListView;
                                this.$position = i;
                                this.$musicItem = musicBuzModel;
                                this.$newName = objectRef;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass2(this.this$0, this.$position, this.$musicItem, this.$newName, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                C2260501DSz c2260501DSz = null;
                                if (i != 0) {
                                    if (i == 1) {
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                                    ImportMediaListView$doRename$1$2$2$result$1 importMediaListView$doRename$1$2$2$result$1 = new ImportMediaListView$doRename$1$2$2$result$1(this.$musicItem, this.$newName, null);
                                    this.label = 1;
                                    obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, importMediaListView$doRename$1$2$2$result$1, this);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                if (!((Boolean) obj).booleanValue()) {
                                    DmtToast.makeNeutralToast(this.this$0.getContext(), R.string.__res_0x7f1129df).show();
                                } else {
                                    C2260501DSz c2260501DSz2 = this.this$0.g;
                                    if (c2260501DSz2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                    } else {
                                        c2260501DSz = c2260501DSz2;
                                    }
                                    c2260501DSz.notifyItemChanged(this.$position);
                                    InterfaceC2260471DSw interfaceC2260471DSw = this.this$0.r;
                                    if (interfaceC2260471DSw != null) {
                                        interfaceC2260471DSw.LJJJJ(3, this.$musicItem);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.CharSequence, java.lang.String] */
                        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.CharSequence, java.lang.String] */
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            Editable text;
                            int i3;
                            boolean z;
                            int i4;
                            boolean z2;
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            EditText editText = objectRef.element;
                            if (editText != null) {
                                text = editText.getText();
                            } else {
                                text = null;
                            }
                            String strValueOf = String.valueOf(text);
                            int length = strValueOf.length() - 1;
                            int i5 = 0;
                            boolean z3 = false;
                            while (i5 <= length) {
                                if (!z3) {
                                    i4 = i5;
                                } else {
                                    i4 = length;
                                }
                                if (Intrinsics.compare((int) strValueOf.charAt(i4), 32) <= 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z3) {
                                    if (!z2) {
                                        z3 = true;
                                    } else {
                                        i5++;
                                    }
                                } else if (!z2) {
                                    break;
                                } else {
                                    length--;
                                }
                            }
                            ?? string = strValueOf.subSequence(i5, length + 1).toString();
                            objectRef2.element = string;
                            String strReplace = new Regex("[ ]{2,}").replace((CharSequence) string, " ");
                            int length2 = strReplace.length() - 1;
                            int i6 = 0;
                            boolean z4 = false;
                            while (i6 <= length2) {
                                if (!z4) {
                                    i3 = i6;
                                } else {
                                    i3 = length2;
                                }
                                if (Intrinsics.compare((int) strReplace.charAt(i3), 32) <= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z4) {
                                    if (!z) {
                                        z4 = true;
                                    } else {
                                        i6++;
                                    }
                                } else if (!z) {
                                    break;
                                } else {
                                    length2--;
                                }
                            }
                            ?? string2 = strReplace.subSequence(i6, length2 + 1).toString();
                            objectRef2.element = string2;
                            if (!Pattern.matches("[._ \\u0030-\\u0039\\u0041-\\u005A\\u005F\\u0061-\\u007A\\u00C0-\\u02B8\\u0370-\\u058F\\u0600-\\u077F\\u0900-\\u1DBF\\u1E00-\\u1FFF\\u2150-\\u218F\\u2C00-\\u2DDF\\u2E80-\\u2FDF\\u3040-\\u31FF\\u3400-\\u4DBF\\u4E00-\\uA6FF\\uA720-\\uABFF\\uAC00-\\uD7A3]+", string2)) {
                                DmtToast.makeNeutralToast(importMediaListView.getContext(), R.string.__res_0x7f1129e0).show();
                            } else {
                                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(importMediaListView, i, musicBuzModelLLLLL, objectRef2, null), 3, null);
                            }
                        }
                    };
                    c2260291DSe.LIZLLL = "确认";
                    c2260291DSe.LJ = new ACListenerS538S0100000_9(onClickListener, 17);
                    DialogInterfaceOnClickListenerC2260351DSk dialogInterfaceOnClickListenerC2260351DSk = new DialogInterface.OnClickListener() { // from class: X.1DSk
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                        }
                    };
                    c2260291DSe.LJI = "取消";
                    c2260291DSe.LJII = new ACListenerS538S0100000_9(dialogInterfaceOnClickListenerC2260351DSk, 16);
                    C2260281DSd.LIZ(context, c0gkk).LIZIZ();
                }
            }
        } else {
            final ImportMediaListView importMediaListView2 = (ImportMediaListView) aLambdaS144S0101000_48.l0;
            int i2 = aLambdaS144S0101000_48.i1;
            C2260501DSz c2260501DSz3 = importMediaListView2.g;
            if (c2260501DSz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c2260501DSz = c2260501DSz3;
            }
            final MusicBuzModel musicBuzModelLLLLL2 = c2260501DSz.LLLLL(i2);
            if (musicBuzModelLLLLL2 != null) {
                C1DNW c1dnwLJFF2 = C1234190i74.LIZ.LJFF();
                MusicEditMobParams musicEditMobParams2 = importMediaListView2.f11407t;
                c1dnwLJFF2.LJJIJIIJIL(musicEditMobParams2.LIZJ, musicEditMobParams2.LJ.invoke(), importMediaListView2.f11407t.LIZ, "delete");
                importMediaListView2.LJ(musicBuzModelLLLLL2);
                Context context2 = importMediaListView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C0GKK c0gkk2 = new C0GKK();
                C2260291DSe c2260291DSe2 = c0gkk2.LIZ;
                c2260291DSe2.LIZIZ = "确认删除该音频?";
                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doDelete$1$1

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doDelete$1$1$1", f = "ImportMediaListView.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView$doDelete$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ MusicBuzModel $musicItem;
                        public int label;
                        public final /* synthetic */ ImportMediaListView this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(ImportMediaListView importMediaListView, MusicBuzModel musicBuzModel, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = importMediaListView;
                            this.$musicItem = musicBuzModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, this.$musicItem, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            C2260501DSz c2260501DSz = null;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                                ImportMediaListView$doDelete$1$1$1$result$1 importMediaListView$doDelete$1$1$1$result$1 = new ImportMediaListView$doDelete$1$1$1$result$1(this.$musicItem, null);
                                this.label = 1;
                                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, importMediaListView$doDelete$1$1$1$result$1, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (((Boolean) obj).booleanValue()) {
                                C2260501DSz c2260501DSz2 = this.this$0.g;
                                if (c2260501DSz2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                } else {
                                    c2260501DSz = c2260501DSz2;
                                }
                                MusicBuzModel item = this.$musicItem;
                                c2260501DSz.getClass();
                                Intrinsics.checkNotNullParameter(item, "item");
                                int iIndexOf = ((ArrayList) c2260501DSz.e).indexOf(item);
                                if (iIndexOf >= 0) {
                                    c2260501DSz.notifyItemRemoved(iIndexOf);
                                    ((ArrayList) c2260501DSz.e).remove(iIndexOf);
                                }
                                InterfaceC2260471DSw interfaceC2260471DSw = this.this$0.r;
                                if (interfaceC2260471DSw != null) {
                                    interfaceC2260471DSw.LJJJJ(2, this.$musicItem);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(importMediaListView2, musicBuzModelLLLLL2, null), 3, null);
                    }
                };
                c2260291DSe2.LIZLLL = "删除";
                c2260291DSe2.LJ = new ACListenerS538S0100000_9(onClickListener2, 17);
                DialogInterfaceOnClickListenerC2260341DSj dialogInterfaceOnClickListenerC2260341DSj = new DialogInterface.OnClickListener() { // from class: X.1DSj
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                    }
                };
                c2260291DSe2.LJI = "取消";
                c2260291DSe2.LJII = new ACListenerS538S0100000_9(dialogInterfaceOnClickListenerC2260341DSj, 16);
                C2260281DSd.LIZ(context2, c0gkk2).LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(int i, NoticeTagFilterPresenter noticeTagFilterPresenter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = noticeTagFilterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(ImportMediaListView importMediaListView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = importMediaListView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(RecentMusicListView recentMusicListView, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = recentMusicListView;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = duetAndDownloadPermissionDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(Ref.IntRef intRef, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = intRef;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(CoCreateUserSearchAdapter coCreateUserSearchAdapter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = coCreateUserSearchAdapter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S0101000_48(Message message, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = message;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS144S0101000_48(Map map, Map<String, Aweme> map2, int i) {
        super(1);
        this.$t = i;
        this.l0 = map;
        this.i1 = map2;
    }
}
