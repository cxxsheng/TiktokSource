package com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji;

import X.C08P8;
import X.C08TK;
import X.C0M7Q;
import X.C1734420v7t;
import X.C1734760v8R;
import X.C1737180vCL;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739100vFR;
import X.C1739260vFh;
import X.C1739270vFi;
import X.C1739290vFk;
import X.C1739390vFu;
import X.C1739530vG8;
import X.C1740710vI2;
import X.C1754620veT;
import X.C558860LpB;
import X.InterfaceC1512505pI;
import X.InterfaceC1734870v8c;
import X.InterfaceC1735440v9X;
import X.InterfaceC1739310vFm;
import X.InterfaceC1739320vFn;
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
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiDataRepository;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.EmojiSearchDialogAdapter;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.AutoLineLayoutManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS1019S0100000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class DiscoverEmoticonFragment extends ImHintDialogFragment implements InterfaceC1512505pI {
    public static final C1737180vCL Companion = new C1737180vCL();
    public final int SEARCH_HEIGHT_HIGH;
    public ImageView clearBtn;
    public final Lazy dataListener$delegate;
    public C1739100vFR discoverEmoticonComponent;
    public DmtEditText editText;
    public EmojiSearchDialogAdapter emojiAdapter;
    public RecyclerView emojiRecyclerView;
    public InterfaceC1739320vFn fragmentChangeListener;
    public String lastKeyWord;
    public int nextCursor;
    public View panelLine;
    public EmojiChooseParams params;
    public final InterfaceC1739310vFm popHelper;
    public boolean resetKeyBoard;
    public LinearLayout rootView;
    public RelativeLayout searchContent;
    public final Lazy searchEmojiClickProxy$delegate;
    public AutoRTLImageView searchIcon;
    public String searchKey;
    public RelativeLayout searchResultRl;
    public InterfaceC1734870v8c sendListener;
    public SessionInfo sessionInfo;
    public String source;
    public final TextWatcher textChangeListener;
    public DmtTextView textHint;
    public String keyWord = "";
    public String comeFrom = "from_search_tab";
    public int emojiType = 4;
    public final Lazy dataRepository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 335));
    public final Lazy interceptViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 336));
    public String tagKeyWord = "";
    public List<C1734760v8R> emojiList = new ArrayList();
    public Set<String> itemShowBobSet = new LinkedHashSet();
    public final C1739290vFk techMonitor = new C1739290vFk();

    public static /* synthetic */ void getEmojiType$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/feature/searchemoji/DiscoverEmoticonFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DiscoverEmoticonFragment";
    }

    public final String getComeFrom() {
        return this.comeFrom;
    }

    public final C1739100vFR getDiscoverEmoticonComponent() {
        return this.discoverEmoticonComponent;
    }

    public final int getEmojiType() {
        return this.emojiType;
    }

    public final InterfaceC1739320vFn getFragmentChangeListener() {
        return this.fragmentChangeListener;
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

    public final String getTagKeyWord() {
        return this.tagKeyWord;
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

    public final C1739260vFh getInterceptViewModel() {
        return (C1739260vFh) this.interceptViewModel$delegate.getValue();
    }

    public final C08TK getSearchEmojiClickProxy() {
        return (C08TK) this.searchEmojiClickProxy$delegate.getValue();
    }

    private final String getEnterFrom() {
        String enterFrom;
        EmojiExtParams emojiExtParams;
        EmojiChooseParams emojiChooseParams = this.params;
        if (emojiChooseParams != null && (emojiExtParams = emojiChooseParams.extParams) != null) {
            enterFrom = emojiExtParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (enterFrom != null && enterFrom.length() != 0) {
            return enterFrom;
        }
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
            return "chat_half";
        }
        return "chat";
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
            int i = this.nextCursor;
            String str2 = this.source;
            if (str2 == null) {
                str2 = "im_search";
            }
            getDataRepository().Zk1(C0M7Q.LIZ(zIsGroupChat, 0, str, conversationId, str2, i, true), "search_emoji", this.techMonitor);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getDataRepository().bl1(getDataListener());
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "DiscoverEmoticonFragment_onDestroy");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0vFW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getInterceptViewModel().Zk1();
                EventBusWrapper.post(new C1734650v8G(this.a.getResetKeyBoard(), this.a.getSessionInfo()));
            }
        }, 200L);
        NotificationManager.LIZ().LJJJJLI();
        InterfaceC1739320vFn interfaceC1739320vFn = this.fragmentChangeListener;
        if (interfaceC1739320vFn != null) {
            interfaceC1739320vFn.onDestroy();
        }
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

    public final void initEvent() {
        Editable text;
        EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.emojiAdapter;
        if (emojiSearchDialogAdapter != null) {
            emojiSearchDialogAdapter.o = this;
        }
        DmtEditText dmtEditText = this.editText;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(this.textChangeListener);
        }
        ImageView imageView = this.clearBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2381));
        }
        ImageView imageView2 = this.clearBtn;
        if (imageView2 != null) {
            DmtEditText dmtEditText2 = this.editText;
            if (dmtEditText2 != null) {
                text = dmtEditText2.getText();
            } else {
                text = null;
            }
            int length = String.valueOf(text).length();
            int i = 0;
            if (length <= 0) {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
        DmtEditText dmtEditText3 = this.editText;
        if (dmtEditText3 != null) {
            dmtEditText3.setText(this.keyWord);
        }
        DmtEditText dmtEditText4 = this.editText;
        if (dmtEditText4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText4, new ATListenerS640S0100000_34(this, 12));
        }
        DmtEditText dmtEditText5 = this.editText;
        if (dmtEditText5 != null) {
            dmtEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0vFb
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
            recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 10));
        }
        getInterceptViewModel().Yk1();
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    public DiscoverEmoticonFragment() {
        Context context = getContext();
        this.SEARCH_HEIGHT_HIGH = (ScreenUtils.getScreenHeight(context == null ? C1740710vI2.LIZJ() : context) * 17) / 20;
        IEmojiService iEmojiService = EmojiServiceProxy.get();
        Context context2 = getContext();
        this.popHelper = iEmojiService.LJJIJIL(context2 == null ? C1740710vI2.LIZJ() : context2);
        this.textChangeListener = new TextWatcher() { // from class: X.0vFT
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
                C1739100vFR discoverEmoticonComponent = this.a.getDiscoverEmoticonComponent();
                if (discoverEmoticonComponent != null) {
                    discoverEmoticonComponent.LIZ(false);
                }
                RelativeLayout relativeLayout = this.a.searchResultRl;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                RecyclerView recyclerView = this.a.emojiRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setNestedScrollingEnabled(true);
                }
                C1739290vFk c1739290vFk = this.a.techMonitor;
                if (charSequence != null) {
                    string2 = charSequence.toString();
                } else {
                    string2 = null;
                }
                c1739290vFk.LIZJ(string2);
                if (string.length() == 0) {
                    C1739100vFR discoverEmoticonComponent2 = this.a.getDiscoverEmoticonComponent();
                    if (discoverEmoticonComponent2 != null) {
                        discoverEmoticonComponent2.LIZ(true);
                    }
                    RelativeLayout relativeLayout2 = this.a.searchResultRl;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setVisibility(8);
                    }
                    RecyclerView recyclerView2 = this.a.emojiRecyclerView;
                    if (recyclerView2 != null) {
                        recyclerView2.setNestedScrollingEnabled(false);
                    }
                    DiscoverEmoticonFragment discoverEmoticonFragment = this.a;
                    discoverEmoticonFragment.lastKeyWord = string;
                    EmojiSearchDialogAdapter emojiSearchDialogAdapter = discoverEmoticonFragment.emojiAdapter;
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
                String str2 = this.a.source;
                if (str2 == null) {
                    str2 = "im_search";
                }
                this.a.getDataRepository().Zk1(C0M7Q.LIZ(zIsGroupChat, 0, string, str, str2, 0, false), "search_emoji", this.a.techMonitor);
                this.a.lastKeyWord = string;
            }
        };
        this.searchEmojiClickProxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 337));
        this.dataListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 334));
    }

    public final void setDiscoverEmoticonComponent(C1739100vFR c1739100vFR) {
        this.discoverEmoticonComponent = c1739100vFR;
    }

    public final void setEmojiType(int i) {
        this.emojiType = i;
    }

    public final void setFragmentChangeListener(InterfaceC1739320vFn interfaceC1739320vFn) {
        this.fragmentChangeListener = interfaceC1739320vFn;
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

    public final void setTagKeyWord(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagKeyWord = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC1739320vFn interfaceC1739320vFn = this.fragmentChangeListener;
        if (interfaceC1739320vFn != null) {
            interfaceC1739320vFn.onCreate();
        }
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

    private final boolean isItemCanMobShow(Emoji emoji) {
        String strValueOf = String.valueOf(emoji.getId());
        if (this.itemShowBobSet.contains(strValueOf)) {
            return false;
        }
        this.itemShowBobSet.add(strValueOf);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        getDataRepository().Yk1(getDataListener());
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0vFZ
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                this.a.onDialogShow();
                View view = null;
                if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final DiscoverEmoticonFragment discoverEmoticonFragment = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(discoverEmoticonFragment.getSEARCH_HEIGHT_HIGH());
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0vFY
                            public boolean LIZ = true;
                            public final double LIZIZ = -0.5d;

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View p0, int i) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                if (i == 5) {
                                    discoverEmoticonFragment.dismiss();
                                }
                                C1739100vFR discoverEmoticonComponent = discoverEmoticonFragment.getDiscoverEmoticonComponent();
                                if (discoverEmoticonComponent != null) {
                                    discoverEmoticonComponent.LJIIJ = i;
                                }
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View p0, float f) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                double d = f;
                                double d2 = this.LIZIZ;
                                if (d < d2 && this.LIZ) {
                                    KeyboardUtils.dismissKeyboard(discoverEmoticonFragment.editText);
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

    private final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        this.rootView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyk);
        this.emojiRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc9);
        this.editText = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w8e);
        this.clearBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w5q);
        this.textHint = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w9_);
        this.searchResultRl = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfp);
        EmojiServiceProxy.get().LJIILJJIL();
        C1739270vFi.LIZ.LIZ();
        EmojiSearchDialogAdapter emojiSearchDialogAdapter = new EmojiSearchDialogAdapter(getSearchEmojiClickProxy(), this.params, this.comeFrom);
        this.emojiAdapter = emojiSearchDialogAdapter;
        C1739290vFk techMonitor = this.techMonitor;
        Intrinsics.checkNotNullParameter(techMonitor, "techMonitor");
        emojiSearchDialogAdapter.D = techMonitor;
        EmojiSearchDialogAdapter emojiSearchDialogAdapter2 = this.emojiAdapter;
        if (emojiSearchDialogAdapter2 != null) {
            emojiSearchDialogAdapter2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextReverse3);
        }
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
        if (iLIZLLL <= 0) {
            iLIZLLL = 4;
        }
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(getContext(), iLIZLLL, 0);
        RecyclerView recyclerView = this.emojiRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(wrapGridLayoutManager);
            recyclerView.setAdapter(this.emojiAdapter);
            EmojiSearchDialogAdapter emojiSearchDialogAdapter3 = this.emojiAdapter;
            if (emojiSearchDialogAdapter3 != null) {
                emojiSearchDialogAdapter3.LLLLZIL(recyclerView);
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

    /* JADX WARN: Type inference failed for: r4v0, types: [X.08Pt, X.0vFN] */
    private final void initDiscoverEmoticon(View view) {
        final Pair pair;
        final C1739100vFR c1739100vFR = new C1739100vFR(view);
        this.discoverEmoticonComponent = c1739100vFR;
        ?? r4 = new InterfaceC2155408Pt() { // from class: X.0vFN
            @Override // X.InterfaceC2155408Pt
            public final void LIZJ(Emoji emoji, int i) {
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                this.LIZ.logHotEmojiShowOrClick(emoji, i, false);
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
                DiscoverEmoticonFragment discoverEmoticonFragment = this.LIZ;
                DmtEditText dmtEditText = discoverEmoticonFragment.editText;
                if (dmtEditText != null) {
                    dmtEditText.setText(new SpannableStringBuilder(keyWordItem.LIZ));
                    dmtEditText.setSelection(keyWordItem.LIZ.length());
                    discoverEmoticonFragment.setTagKeyWord(keyWordItem.LIZ);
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
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZLLL = emoji;
                return this.LIZ.showEmojiPopWindow(view2, baseEmoji, i - 1, "long_press_search_hot_emoji");
            }

            @Override // X.InterfaceC2155408Pt
            public final void LJ(int i, View view2, Emoji emoji) {
                String str;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                HashMap map = new HashMap();
                map.put("emoji_enter_method", "hot");
                if (!ABIMEmojiMobOpt.LIZ() && !ABIMSendMessageResponseMobRefactor.LIZ()) {
                    str = "search";
                } else {
                    str = "click_search_hot";
                }
                map.put("mob_emoji_enter_method", str);
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZLLL = emoji;
                this.LIZ.logHotEmojiShowOrClick(emoji, i, true);
                this.LIZ.dismiss();
                InterfaceC1734870v8c sendListener = this.LIZ.getSendListener();
                if (sendListener != null) {
                    sendListener.LIZIZ(view2, baseEmoji, map);
                }
            }
        };
        c1739100vFR.LIZIZ = (ImNestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1739100vFR.LIZ, R.id.f7w);
        c1739100vFR.LIZJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1739100vFR.LIZ, R.id._06u_res_0x7f0ab0a2);
        c1739100vFR.LIZLLL = new C1739390vFu(r4);
        final Ref.IntRef intRef = new Ref.IntRef();
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
        intRef.element = iLIZLLL;
        int i = 4;
        if (iLIZLLL <= 0) {
            intRef.element = 4;
        }
        float fDip2Px = UIUtils.dip2Px(c1739100vFR.LIZ.getContext(), 16.0f);
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        float fLJFF = EmojiColumnsHelper.LJFF(0, 0, c1739100vFR.LJII) - (fDip2Px * 2);
        int iLIZLLL2 = EmojiColumnsHelper.LIZLLL(0, 0);
        if (iLIZLLL2 > 0) {
            i = iLIZLLL2;
        }
        float f = fLJFF * 1.0f;
        int i2 = (int) ((f - (c1739100vFR.LJIIIIZZ * i)) / (i - 1));
        int iDip2Px = (int) UIUtils.dip2Px(c1739100vFR.LJII, 8.0f);
        if (i2 > iDip2Px) {
            pair = new Pair(Integer.valueOf(c1739100vFR.LJIIIIZZ), Integer.valueOf(i2));
        } else {
            pair = new Pair(Integer.valueOf((int) ((f - (r7 * iDip2Px)) / i)), Integer.valueOf(iDip2Px));
        }
        RecyclerView recyclerView = c1739100vFR.LIZJ;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapGridLayoutManager(recyclerView.getRootView().getContext(), intRef.element, 0));
            recyclerView.setAdapter(c1739100vFR.LIZLLL);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05XP
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition >= 1) {
                        int i3 = (childAdapterPosition - 1) % intRef.element;
                        outRect.left = (pair.getSecond().intValue() * i3) / intRef.element;
                        outRect.right = pair.getSecond().intValue() - (((i3 + 1) * pair.getSecond().intValue()) / intRef.element);
                        outRect.top = (int) UIUtils.dip2Px(c1739100vFR.LJII, 12.0f);
                        outRect.bottom = (int) UIUtils.dip2Px(c1739100vFR.LJII, 12.0f);
                    }
                }
            });
        }
        ImNestedCoordinatorLayout imNestedCoordinatorLayout = c1739100vFR.LIZIZ;
        if (imNestedCoordinatorLayout != null) {
            imNestedCoordinatorLayout.setNeedInterceptScroll(new ALambdaS1019S0100000_34(c1739100vFR, 1));
        }
        c1739100vFR.LJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1739100vFR.LIZ, R.id.ks8);
        c1739100vFR.LJFF = new C08P8(r4, c1739100vFR.LJIIL);
        c1739100vFR.LJI = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1739100vFR.LIZ, R.id.fgq);
        RecyclerView recyclerView2 = c1739100vFR.LJ;
        if (recyclerView2 != null) {
            AutoLineLayoutManager autoLineLayoutManager = new AutoLineLayoutManager();
            autoLineLayoutManager.setAutoMeasureEnabled(true);
            recyclerView2.setLayoutManager(autoLineLayoutManager);
            recyclerView2.setAdapter(c1739100vFR.LJFF);
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05U2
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
        AppBarLayout appBarLayout = c1739100vFR.LJI;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0vFj
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i3) {
                    c1739100vFR.LJIIIZ = i3;
                }
            });
        }
        if (this.keyWord.length() == 0) {
            C1739100vFR c1739100vFR2 = this.discoverEmoticonComponent;
            if (c1739100vFR2 != null) {
                c1739100vFR2.LIZ(true);
            }
            RelativeLayout relativeLayout = this.searchResultRl;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initEvent();
        initDiscoverEmoticon(view);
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
        c1739000vFH.LJ = "search";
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
        c1739040vFL.LIZ.LJIIJ = str;
        String str3 = c1734760v8R.LJIIL;
        if (str3 != null) {
            str2 = str3;
        }
        C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
        c1739000vFH2.LJIJJ = str2;
        c1739000vFH2.LJJII = c1734760v8R.LJIIZILJ;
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(requireActivity()), R.layout.__res_0x7f0d180a, viewGroup, false);
    }

    public final void logHotEmojiShowOrClick(Emoji emoji, int i, boolean z) {
        String str;
        String str2;
        String conversationId;
        String imprId;
        if (!z && !isItemCanMobShow(emoji)) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        C1739040vFL c1739040vFL = new C1739040vFL();
        c1739040vFL.LIZ.LIZ = getEnterFrom();
        if (!ABIMEmojiMobOpt.LIZ()) {
            str = "search";
        } else {
            str = "hot";
        }
        c1739040vFL.LIZ.LJJIFFI = str;
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        c1739040vFL.LIZ.LJIILLIIL = EmojiBusinessMobHelper.LJI(this.params);
        SessionInfo sessionInfo = this.sessionInfo;
        String conversationId2 = null;
        if (sessionInfo != null) {
            if (sessionInfo.isSingleChat()) {
                str2 = "private";
            } else if (sessionInfo.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "";
            }
        } else {
            str2 = null;
        }
        c1739040vFL.LIZ.LJIIJ = str2;
        SessionInfo sessionInfo2 = this.sessionInfo;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        c1739040vFL.LIZ.LJIIIIZZ = conversationId;
        LogPbBean logPb = emoji.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJJII = imprId;
        c1739000vFH.LJ = "search";
        c1739040vFL.LIZ("hot_emoji");
        SessionInfo sessionInfo3 = this.sessionInfo;
        if (sessionInfo3 != null && sessionInfo3.isSingleChat()) {
            SessionInfo sessionInfo4 = this.sessionInfo;
            if (sessionInfo4 != null) {
                conversationId2 = sessionInfo4.getConversationId();
            }
            c1739040vFL.LIZ.LJIIJJI = C1754620veT.LJ(conversationId2);
        }
        BaseEmoji baseEmoji = new BaseEmoji();
        baseEmoji.LIZLLL = emoji;
        if (z) {
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LIZLLL = "click_search_hot";
            EmojiBusinessMobHelper.LJIIIZ(-1, c1739000vFH2, baseEmoji, i);
            return;
        }
        EmojiBusinessMobHelper.LJIIJ(-1, c1739040vFL.LIZ, emoji.hashCode(), baseEmoji, i, true, false, false, 128);
    }

    public final boolean showEmojiPopWindow(View view, BaseEmoji baseEmoji, int i, String str) {
        String enterFrom;
        String awemeId;
        String commentId;
        long jLongValue;
        String convId;
        long id;
        String singleHeyCanId;
        Long longOrNull;
        Long toUserId;
        boolean z = false;
        int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
        if (iLIZLLL <= 0) {
            iLIZLLL = 4;
        }
        EmojiChooseParams emojiChooseParams = this.params;
        if (emojiChooseParams != null) {
            C1739040vFL c1739040vFL = new C1739040vFL();
            if (emojiChooseParams.getCallerType() == 0) {
                z = true;
            }
            c1739040vFL.LIZ.LIZIZ = z;
            EmojiExtParams emojiExtParams = emojiChooseParams.extParams;
            String chatType = null;
            if (emojiExtParams != null) {
                enterFrom = emojiExtParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1739040vFL.LIZ.LIZ = enterFrom;
            EmojiExtParams emojiExtParams2 = emojiChooseParams.extParams;
            if (emojiExtParams2 != null) {
                awemeId = emojiExtParams2.getAwemeId();
            } else {
                awemeId = null;
            }
            c1739040vFL.LIZ.LJFF = awemeId;
            EmojiExtParams emojiExtParams3 = emojiChooseParams.extParams;
            if (emojiExtParams3 != null) {
                commentId = emojiExtParams3.getCommentId();
            } else {
                commentId = null;
            }
            c1739040vFL.LIZ.LJI = commentId;
            EmojiExtParams emojiExtParams4 = emojiChooseParams.extParams;
            long resourcesId = -1;
            if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null) {
                jLongValue = toUserId.longValue();
            } else {
                jLongValue = -1;
            }
            c1739040vFL.LIZ.LJIIJJI = jLongValue;
            EmojiExtParams emojiExtParams5 = emojiChooseParams.extParams;
            if (emojiExtParams5 != null) {
                convId = emojiExtParams5.getConvId();
            } else {
                convId = null;
            }
            c1739040vFL.LIZ.LJIIIIZZ = convId;
            EmojiExtParams emojiExtParams6 = emojiChooseParams.extParams;
            if (emojiExtParams6 != null) {
                chatType = emojiExtParams6.getChatType();
            }
            c1739040vFL.LIZ.LJIIJ = chatType;
            Emoji detailEmoji = baseEmoji.getDetailEmoji();
            if (detailEmoji != null && (singleHeyCanId = detailEmoji.getSingleHeyCanId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId)) != null) {
                id = longOrNull.longValue();
            } else {
                Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                if (detailEmoji2 != null) {
                    id = detailEmoji2.getId();
                } else {
                    id = -1;
                }
            }
            c1739040vFL.LIZ.LJIILIIL = id;
            Emoji detailEmoji3 = baseEmoji.getDetailEmoji();
            if (detailEmoji3 != null) {
                resourcesId = detailEmoji3.getResourcesId();
            }
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LJIILJJIL = resourcesId;
            c1739000vFH.LJIILL = "pop_click";
            C1739530vG8 c1739530vG8 = new C1739530vG8(view, baseEmoji, c1739000vFH, 4);
            c1739530vG8.LJ = i % iLIZLLL;
            c1739530vG8.LJI = emojiChooseParams;
            c1739530vG8.LJIIJ = true;
            c1739530vG8.LJIILIIL = str;
            this.popHelper.LIZ(c1739530vG8);
        }
        return true;
    }
}
