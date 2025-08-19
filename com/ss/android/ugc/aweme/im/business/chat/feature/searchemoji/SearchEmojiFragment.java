package com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji;

import X.C08P8;
import X.C08TK;
import X.C0M7Q;
import X.C1734420v7t;
import X.C1734760v8R;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739080vFP;
import X.C1739140vFV;
import X.C1739260vFh;
import X.C1739270vFi;
import X.C1739290vFk;
import X.C1739300vFl;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1846950y3O;
import X.C558860LpB;
import X.InterfaceC1512505pI;
import X.InterfaceC1734870v8c;
import X.InterfaceC1735440v9X;
import X.InterfaceC1739310vFm;
import X.InterfaceC2155408Pt;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS23S0100000_34;
import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.EmojiSearchDialogAdapter;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.SearchEmojiFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.AutoLineLayoutManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class SearchEmojiFragment extends ImHintDialogFragment implements InterfaceC1512505pI {
    public static final C1739300vFl Companion = new Object() { // from class: X.0vFl
    };
    public final int SEARCH_HEIGHT_HIGH;
    public AutoLineLayoutManager autoLinearLayoutManager;
    public ImageView clearBtn;
    public final Lazy dataListener$delegate;
    public DmtEditText editText;
    public EmojiSearchDialogAdapter emojiAdapter;
    public final Lazy emojiCallBack$delegate;
    public RecyclerView emojiRecyclerView;
    public boolean hasMob;
    public C08P8 hotWordAdapter;
    public LinearLayout hotWordLayout;
    public RecyclerView hotWordRecyclerView;
    public String lastKeyWord;
    public int nextCursor;
    public View panelLine;
    public EmojiChooseParams params;
    public final InterfaceC1739310vFm popHelper;
    public boolean resetKeyBoard;
    public LinearLayout rootView;
    public RelativeLayout searchContent;
    public AutoRTLImageView searchIcon;
    public String searchKey;
    public RelativeLayout searchResultRl;
    public InterfaceC1734870v8c sendListener;
    public SessionInfo sessionInfo;
    public final TextWatcher textChangeListener;
    public DmtTextView textHint;
    public String keyWord = "";
    public String comeFrom = "from_search_tab";
    public int emojiType = 4;
    public final Lazy dataRepository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 340));
    public final Lazy interceptViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 342));
    public List<C1734760v8R> emojiList = new ArrayList();
    public Set<String> itemShowBobSet = new LinkedHashSet();
    public final C1739290vFk techMonitor = new C1739290vFk();
    public final C1739140vFV keyWordCounter = new C1739140vFV();

    public static /* synthetic */ void getEmojiType$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/searchemoji/SearchEmojiFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchEmojiFragment";
    }

    public final String getComeFrom() {
        return this.comeFrom;
    }

    public final int getEmojiType() {
        return this.emojiType;
    }

    public final String getKeyWord() {
        return this.keyWord;
    }

    public final EmojiChooseParams getParams() {
        return this.params;
    }

    public final boolean getResetKeyBoard() {
        return this.resetKeyBoard;
    }

    public final int getSEARCH_HEIGHT_HIGH() {
        return this.SEARCH_HEIGHT_HIGH;
    }

    public final InterfaceC1734870v8c getSendListener() {
        return this.sendListener;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final TextWatcher getTextChangeListener() {
        return this.textChangeListener;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        KeyboardUtils.dismissKeyboard(this.editText);
        this.lastKeyWord = null;
        super.dismiss();
    }

    public final InterfaceC1735440v9X getDataListener() {
        return (InterfaceC1735440v9X) this.dataListener$delegate.getValue();
    }

    public final AutoEmojiDataRepository getDataRepository() {
        return (AutoEmojiDataRepository) this.dataRepository$delegate.getValue();
    }

    public final C08TK getEmojiCallBack() {
        return (C08TK) this.emojiCallBack$delegate.getValue();
    }

    public final C1739260vFh getInterceptViewModel() {
        return (C1739260vFh) this.interceptViewModel$delegate.getValue();
    }

    private final List<String> getDefaultHotList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"哈哈", "在吗", "笑死", "厉害", "抱抱", "无语"});
    }

    public final void tryMobSearchTab() {
        if (this.hasMob) {
            return;
        }
        this.hasMob = true;
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.0vFf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.keyWordCounter.LIZ();
                }
            }, 1000L);
        }
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        String conversationId;
        String str = this.searchKey;
        if (str != null) {
            boolean zIsGroupChat = false;
            SessionInfo sessionInfo = this.sessionInfo;
            if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                conversationId = "";
            }
            SessionInfo sessionInfo2 = this.sessionInfo;
            if (sessionInfo2 != null) {
                zIsGroupChat = sessionInfo2.isGroupChat();
            }
            getDataRepository().Zk1(C0M7Q.LIZ(zIsGroupChat, 0, str, conversationId, "im_search", this.nextCursor, true), "search_emoji", this.techMonitor);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getDataRepository().bl1(getDataListener());
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "SearchEmojiFragment_onDestroy");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0vFX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getInterceptViewModel().Zk1();
                EventBusWrapper.post(new C1734650v8G(this.a.getResetKeyBoard(), this.a.getSessionInfo()));
            }
        }, 200L);
        NotificationManager.LIZ().LJJJJLI();
    }

    private final void tryAdaptLightDark() {
        Context context;
        EmojiChooseParams emojiChooseParams = this.params;
        if (emojiChooseParams != null && emojiChooseParams.lightDarkMode && TiktokSkinHelper.isNightMode() && (context = getContext()) != null) {
            LinearLayout linearLayout = this.rootView;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.im_notice_guide_bg_dark);
            }
            View view = this.panelLine;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_search_quaternary_dark);
            }
            RelativeLayout relativeLayout = this.searchContent;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundResource(R.drawable.im_bg_gif_search_edit_dark);
            }
            AutoRTLImageView autoRTLImageView = this.searchIcon;
            if (autoRTLImageView != null) {
                autoRTLImageView.setImageResource(R.drawable.__res_0x7f081c3c);
            }
            DmtEditText dmtEditText = this.editText;
            if (dmtEditText != null) {
                dmtEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            DmtEditText dmtEditText2 = this.editText;
            if (dmtEditText2 != null) {
                dmtEditText2.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            }
            ImageView imageView = this.clearBtn;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_ic_search_clear_keyword_dark);
            }
            DmtTextView dmtTextView = this.textHint;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.emojiAdapter;
            if (emojiSearchDialogAdapter != null) {
                emojiSearchDialogAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
            }
        }
    }

    public SearchEmojiFragment() {
        Context context = getContext();
        this.SEARCH_HEIGHT_HIGH = (ScreenUtils.getScreenHeight(context == null ? C1740710vI2.LIZJ() : context) * 17) / 20;
        IEmojiService iEmojiService = EmojiServiceProxy.get();
        Context context2 = getContext();
        this.popHelper = iEmojiService.LJJIJIL(context2 == null ? C1740710vI2.LIZJ() : context2);
        this.textChangeListener = new TextWatcher() { // from class: X.0vFU
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string;
                String string2;
                boolean zIsGroupChat;
                String conversationId;
                int i4;
                String str = "";
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                ImageView imageView = this.a.clearBtn;
                if (imageView != null) {
                    if (charSequence != null && charSequence.length() != 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    imageView.setVisibility(i4);
                }
                LinearLayout linearLayout = this.a.hotWordLayout;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                RelativeLayout relativeLayout = this.a.searchResultRl;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                C1739290vFk c1739290vFk = this.a.techMonitor;
                if (charSequence != null) {
                    string2 = charSequence.toString();
                } else {
                    string2 = null;
                }
                c1739290vFk.LIZJ(string2);
                if (string.length() == 0) {
                    LinearLayout linearLayout2 = this.a.hotWordLayout;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    RelativeLayout relativeLayout2 = this.a.searchResultRl;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(8);
                    }
                    SearchEmojiFragment searchEmojiFragment = this.a;
                    searchEmojiFragment.lastKeyWord = string;
                    searchEmojiFragment.tryMobSearchTab();
                    EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.a.emojiAdapter;
                    if (emojiSearchDialogAdapter != null) {
                        emojiSearchDialogAdapter.setData(CollectionsKt__CollectionsKt.emptyList());
                        return;
                    }
                    return;
                }
                if (StringsKt__StringsJVMKt.equals$default(this.a.lastKeyWord, string, false, 2, null)) {
                    return;
                }
                SessionInfo sessionInfo = this.a.getSessionInfo();
                if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null) {
                    str = conversationId;
                }
                SessionInfo sessionInfo2 = this.a.getSessionInfo();
                if (sessionInfo2 != null) {
                    zIsGroupChat = sessionInfo2.isGroupChat();
                } else {
                    zIsGroupChat = false;
                }
                this.a.getDataRepository().Zk1(C0M7Q.LIZ(zIsGroupChat, 0, string, str, "im_search", 0, false), "search_emoji", this.a.techMonitor);
                this.a.lastKeyWord = string;
            }
        };
        this.emojiCallBack$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 341));
        this.dataListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 339));
    }

    public final void initEvent() {
        DmtEditText dmtEditText;
        Editable text;
        int i;
        EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.emojiAdapter;
        if (emojiSearchDialogAdapter != null) {
            emojiSearchDialogAdapter.o = this;
        }
        DmtEditText dmtEditText2 = this.editText;
        if (dmtEditText2 != null) {
            dmtEditText2.addTextChangedListener(this.textChangeListener);
        }
        ImageView imageView = this.clearBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2382));
        }
        ImageView imageView2 = this.clearBtn;
        if (imageView2 != null) {
            DmtEditText dmtEditText3 = this.editText;
            if (dmtEditText3 != null) {
                text = dmtEditText3.getText();
            } else {
                text = null;
            }
            if (String.valueOf(text).length() > 0) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        if (TextUtils.isEmpty(this.keyWord) && (dmtEditText = this.editText) != null) {
            dmtEditText.setFocusable(true);
            dmtEditText.setFocusableInTouchMode(true);
            dmtEditText.requestFocus();
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.0vFe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KeyboardUtils.openKeyboardImplicit(this.a.editText);
                }
            }, 200L);
        }
        DmtEditText dmtEditText4 = this.editText;
        if (dmtEditText4 != null) {
            dmtEditText4.setText(this.keyWord);
        }
        DmtEditText dmtEditText5 = this.editText;
        if (dmtEditText5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText5, new ATListenerS640S0100000_34(this, 13));
        }
        DmtEditText dmtEditText6 = this.editText;
        if (dmtEditText6 != null) {
            dmtEditText6.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0vFc
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                    if (i2 == 3) {
                        KeyboardUtils.dismissKeyboard(this.a.getView());
                        return true;
                    }
                    return false;
                }
            });
        }
        RecyclerView recyclerView = this.emojiRecyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 11));
        }
        getInterceptViewModel().Yk1();
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        if (this.keyWord.length() == 0) {
            tryMobSearchTab();
        }
    }

    public final void setEmojiType(int i) {
        this.emojiType = i;
    }

    public final void setParams(EmojiChooseParams emojiChooseParams) {
        this.params = emojiChooseParams;
    }

    public final void setResetKeyBoard(boolean z) {
        this.resetKeyBoard = z;
    }

    public final void setSendListener(InterfaceC1734870v8c interfaceC1734870v8c) {
        this.sendListener = interfaceC1734870v8c;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public final void setComeFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.comeFrom = str;
    }

    public final void setKeyWord(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyWord = str;
    }

    public final void setLoadMoreWithWord(int i) {
        EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.emojiAdapter;
        if (emojiSearchDialogAdapter != null) {
            emojiSearchDialogAdapter.LLLLLJIL(i);
        }
        EmojiSearchDialogAdapter emojiSearchDialogAdapter2 = this.emojiAdapter;
        if (emojiSearchDialogAdapter2 != null) {
            emojiSearchDialogAdapter2.LLLLLLLLLL();
        }
    }

    private final boolean isItemCanMobShow(C1734760v8R c1734760v8R) {
        String strLIZLLL = c1734760v8R.LIZLLL();
        if (strLIZLLL != null) {
            if (this.itemShowBobSet.contains(strLIZLLL)) {
                return false;
            }
            this.itemShowBobSet.add(strLIZLLL);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        getDataRepository().Yk1(getDataListener());
    }

    private final List<Emoji> toEmoji(List<C1734760v8R> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Emoji emojiLIZIZ = C1734420v7t.LIZIZ((C1734760v8R) it.next());
            if (emojiLIZIZ != null) {
                emojiLIZIZ.setSearchKeyword(this.keyWord);
                arrayList.add(emojiLIZIZ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04qz
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                this.a.onDialogShow();
                View view = null;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final SearchEmojiFragment searchEmojiFragment = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(searchEmojiFragment.getSEARCH_HEIGHT_HIGH());
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04qy
                            public boolean LIZ = true;
                            public final double LIZIZ = -0.5d;

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View p0, int i) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                if (i == 5) {
                                    searchEmojiFragment.dismiss();
                                }
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View p0, float f) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                double d = f;
                                double d2 = this.LIZIZ;
                                if (d < d2 && this.LIZ) {
                                    KeyboardUtils.dismissKeyboard(searchEmojiFragment.editText);
                                    this.LIZ = false;
                                } else {
                                    if (d <= (-d2) || this.LIZ) {
                                        return;
                                    }
                                    this.LIZ = true;
                                }
                            }
                        });
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(50);
        }
        return dialogOnCreateDialog;
    }

    public final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.rootView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyk);
        this.emojiRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc9);
        this.hotWordRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ks8);
        this.hotWordLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fgq);
        this.editText = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w8e);
        this.clearBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w5q);
        this.textHint = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w9_);
        this.searchResultRl = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfp);
        this.hotWordAdapter = new C08P8(new InterfaceC2155408Pt() { // from class: X.0vFO
            @Override // X.InterfaceC2155408Pt
            public final void LIZJ(Emoji emoji, int i) {
                Intrinsics.checkNotNullParameter(emoji, "emoji");
            }

            @Override // X.InterfaceC2155408Pt
            public final void LIZ(C1739080vFP keyWordItem, int i) {
                Intrinsics.checkNotNullParameter(keyWordItem, "keyWordItem");
                C1739050vFM c1739050vFM = new C1739050vFM();
                String str = keyWordItem.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1739050vFM.LIZ = str;
                String strLIZIZ = keyWordItem.LIZIZ();
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                c1739050vFM.LIZIZ = strLIZIZ;
                c1739050vFM.LIZJ = i;
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                EmojiBusinessMobHelper.LJIIJJI(c1739050vFM, "show");
            }

            @Override // X.InterfaceC2155408Pt
            public final void LIZIZ(C1739080vFP keyWordItem, int i) {
                Intrinsics.checkNotNullParameter(keyWordItem, "keyWordItem");
                DmtEditText dmtEditText = this.LIZ.editText;
                if (dmtEditText != null) {
                    dmtEditText.setText(new SpannableStringBuilder(keyWordItem.LIZ));
                    dmtEditText.setSelection(keyWordItem.LIZ.length());
                    KeyboardUtils.dismissKeyboard(dmtEditText);
                }
                C1739050vFM c1739050vFM = new C1739050vFM();
                String str = keyWordItem.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c1739050vFM.LIZ = str;
                String strLIZIZ = keyWordItem.LIZIZ();
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                c1739050vFM.LIZIZ = strLIZIZ;
                c1739050vFM.LIZJ = i;
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                EmojiBusinessMobHelper.LJIIJJI(c1739050vFM, "click");
            }

            @Override // X.InterfaceC2155408Pt
            public final boolean LIZLLL(int i, View view2, Emoji emoji) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                return true;
            }

            @Override // X.InterfaceC2155408Pt
            public final void LJ(int i, View view2, Emoji emoji) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
            }
        }, this.keyWordCounter);
        EmojiServiceProxy.get().LJIILJJIL();
        C1739270vFi.LIZ.LIZ();
        List<String> listLJJIII = EmojiServiceProxy.get().LJJIII();
        if (listLJJIII == null) {
            listLJJIII = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listLJJIII.isEmpty()) {
            listLJJIII = getDefaultHotList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIII, 10));
        Iterator<T> it = listLJJIII.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1739080vFP((String) it.next(), 1));
        }
        C08P8 c08p8 = this.hotWordAdapter;
        if (c08p8 != null) {
            c08p8.setData(arrayList);
        }
        AutoLineLayoutManager autoLineLayoutManager = new AutoLineLayoutManager();
        autoLineLayoutManager.setAutoMeasureEnabled(true);
        this.autoLinearLayoutManager = autoLineLayoutManager;
        RecyclerView recyclerView = this.hotWordRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(autoLineLayoutManager);
            recyclerView.setAdapter(this.hotWordAdapter);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05U1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.left = UnitUtils.dp2px(12.0d);
                    outRect.bottom = UnitUtils.dp2px(12.0d);
                }
            });
        }
        EmojiSearchDialogAdapter emojiSearchDialogAdapter = new EmojiSearchDialogAdapter(getEmojiCallBack(), this.params, this.comeFrom);
        this.emojiAdapter = emojiSearchDialogAdapter;
        C1739290vFk techMonitor = this.techMonitor;
        Intrinsics.checkNotNullParameter(techMonitor, "techMonitor");
        emojiSearchDialogAdapter.D = techMonitor;
        EmojiSearchDialogAdapter emojiSearchDialogAdapter2 = this.emojiAdapter;
        if (emojiSearchDialogAdapter2 != null) {
            emojiSearchDialogAdapter2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextReverse3);
        }
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(getContext(), EmojiColumnsHelper.LIZLLL(0, 0), 0);
        RecyclerView recyclerView2 = this.emojiRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(wrapGridLayoutManager);
            recyclerView2.setAdapter(this.emojiAdapter);
            EmojiSearchDialogAdapter emojiSearchDialogAdapter3 = this.emojiAdapter;
            if (emojiSearchDialogAdapter3 != null) {
                emojiSearchDialogAdapter3.LLLLZIL(recyclerView2);
            }
        }
        this.panelLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyi);
        this.searchContent = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6e);
        this.searchIcon = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0f);
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.SEARCH_HEIGHT_HIGH;
            }
        } else {
            layoutParams = null;
        }
        LinearLayout linearLayout2 = this.rootView;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        }
        tryAdaptLightDark();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initEvent();
    }

    public final void logEmojiViewShow(C1734760v8R c1734760v8R, int i) {
        String conversationId;
        String str;
        if (c1734760v8R == null) {
            return;
        }
        if (!isItemCanMobShow(c1734760v8R)) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        c1739040vFL.LIZ.LIZ = "chat";
        c1739040vFL.LIZ.LJJIFFI = "search";
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(c1734760v8R.LJIIJ())));
        SessionInfo sessionInfo = this.sessionInfo;
        String conversationId2 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJIIIIZZ = conversationId;
        c1739000vFH.LJIILLIIL = "chat";
        SessionInfo sessionInfo2 = this.sessionInfo;
        String str2 = "";
        if (sessionInfo2 != null) {
            if (sessionInfo2.isSingleChat()) {
                str = "private";
            } else if (!sessionInfo2.isGroupChat()) {
                str = "";
            } else {
                str = "group";
            }
        } else {
            str = null;
        }
        C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
        c1739000vFH2.LJIIJ = str;
        c1739000vFH2.LJ = "search";
        String str3 = c1734760v8R.LJIIL;
        if (str3 != null) {
            str2 = str3;
        }
        C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
        c1739000vFH3.LJIJJ = str2;
        c1739000vFH3.LJJII = c1734760v8R.LJIIZILJ;
        SessionInfo sessionInfo3 = this.sessionInfo;
        if (sessionInfo3 != null && sessionInfo3.isSingleChat()) {
            SessionInfo sessionInfo4 = this.sessionInfo;
            if (sessionInfo4 != null) {
                conversationId2 = sessionInfo4.getConversationId();
            }
            c1739040vFL.LIZ.LJIIJJI = C1754620veT.LJ(conversationId2);
        }
        EmojiBusinessMobHelper.LJIIJ(-1, c1739040vFL.LIZ, c1734760v8R.hashCode(), C1734420v7t.LIZ(c1734760v8R), i, true, false, false, 128);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EmojiServiceProxy.get().LJIILJJIL();
        C1739270vFi.LIZ.LIZIZ();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846950y3O.LIZ)), R.layout.__res_0x7f0d1812, viewGroup, false);
    }
}
