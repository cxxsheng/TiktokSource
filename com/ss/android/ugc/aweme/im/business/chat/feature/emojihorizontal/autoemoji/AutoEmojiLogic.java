package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C01G3;
import X.C01Z8;
import X.C0FQE;
import X.C0IQS;
import X.C0M7Q;
import X.C1355800lHD;
import X.C1709030uSw;
import X.C1717500ugb;
import X.C1718850uim;
import X.C1718860uin;
import X.C1719030uj4;
import X.C1734420v7t;
import X.C1734760v8R;
import X.C1735220v9B;
import X.C1735270v9G;
import X.C1735280v9H;
import X.C1735370v9Q;
import X.C1735720v9z;
import X.C1737230vCQ;
import X.C1737480vCp;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1866710yZG;
import X.C195500iM;
import X.C514590Jzy;
import X.C551910Ldy;
import X.C553310LgE;
import X.HandlerC1735160v95;
import X.InterfaceC1717710ugw;
import X.InterfaceC1734660v8H;
import X.InterfaceC1735440v9X;
import X.InterfaceC1737520vCt;
import X.InterfaceC1742080vKF;
import android.app.Activity;
import android.app.ActivityManager;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ImAutoSearchSettings;
import com.ss.android.ugc.aweme.im.abtest.ImInputContainsATSettings;
import com.ss.android.ugc.aweme.im.abtest.ImTextMergeEmojiExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.group.api.rips.GroupAtApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.rips.BasicPriorityLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class AutoEmojiLogic extends BasicPriorityLogic<C1735280v9H> implements AutoEmojiApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1718850uim Companion;
    public final C1718860uin autoEmojiConfig;
    public boolean canLoadMore;
    public C1734760v8R clickStickerBean;
    public final MutableLiveData<C1735220v9B> dataChangeEvent;
    public final Lazy dataListener$delegate;
    public final Lazy dataRepository$delegate;
    public final DraftServiceManager draftApi;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public IEmojiChoosePanel emojiChoosePanel;
    public List<C1734760v8R> emojiList;
    public InterfaceC1742080vKF emojiTabChangeListener;
    public final FragmentActivity fragmentActivity;
    public final ReadOnlyProperty gifRecomReplyApi$delegate;
    public final ReadOnlyProperty groupAtApi$delegate;
    public final Lazy handler$delegate;
    public final ReadOnlyProperty inputApi$delegate;
    public boolean isCurPanelEnable;
    public List<String> itemShowBobSet;
    public int lastInputSize;
    public long lastInputTimeMillis;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public boolean needHide;
    public boolean needRefresh;
    public int nextCursor;
    public final ReadOnlyProperty panelApi$delegate;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final MutableLiveData<String> replaceDataEvent;
    public String searchKey;
    public final SessionInfo sessionInfo;
    public final C1735370v9Q techMonitor;

    public final boolean needAvoidRef() {
        return false;
    }

    public final void resetHideState() {
        this.needHide = false;
    }

    public final C1734760v8R getClickStickerBean() {
        return this.clickStickerBean;
    }

    public final MutableLiveData<C1735220v9B> getDataChangeEvent() {
        return this.dataChangeEvent;
    }

    public final InterfaceC1742080vKF getEmojiTabChangeListener() {
        return this.emojiTabChangeListener;
    }

    public final List<String> getItemShowBobSet() {
        return this.itemShowBobSet;
    }

    public final boolean getNeedHide() {
        return this.needHide;
    }

    public final boolean getNeedRefresh() {
        return this.needRefresh;
    }

    public final MutableLiveData<String> getReplaceDataEvent() {
        return this.replaceDataEvent;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final C1735370v9Q getTechMonitor() {
        return this.techMonitor;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiApi
    public void forceClose() {
        this.needHide = true;
        requestCheckPriority();
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final GifRecomReplyApi getGifRecomReplyApi() {
        return (GifRecomReplyApi) this.gifRecomReplyApi$delegate.getValue(this, $$delegatedProperties[8]);
    }

    private final HandlerC1735160v95 getHandler() {
        return (HandlerC1735160v95) this.handler$delegate.getValue();
    }

    private final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final void closePanelAndResetData() {
        this.emojiList.clear();
        this.nextCursor = 0;
        this.searchKey = null;
        forceClose();
    }

    public final InterfaceC1735440v9X getDataListener() {
        return (InterfaceC1735440v9X) this.dataListener$delegate.getValue();
    }

    public final AutoEmojiDataRepository getDataRepository() {
        return (AutoEmojiDataRepository) this.dataRepository$delegate.getValue();
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final GroupAtApi getGroupAtApi() {
        return (GroupAtApi) this.groupAtApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final String getSource() {
        String str;
        C1718860uin c1718860uin = this.autoEmojiConfig;
        if (c1718860uin == null || (str = c1718860uin.a) == null) {
            return "";
        }
        return str;
    }

    public final void hideRecomReply() {
        GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
        if (gifRecomReplyApi != null) {
            gifRecomReplyApi.closePanel(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(53));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(54));
    }

    public final boolean isGifRecomReplyShowing() {
        LiveData<Boolean> panelShowLiveData;
        Boolean value;
        GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
        if (gifRecomReplyApi != null && (panelShowLiveData = gifRecomReplyApi.getPanelShowLiveData()) != null && (value = panelShowLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void handleLoadMore() {
        String str = this.searchKey;
        if (str == null || !this.canLoadMore) {
            return;
        }
        this.canLoadMore = false;
        String conversationId = this.sessionInfo.getConversationId();
        getDataRepository().Zk1(C0M7Q.LIZ(this.sessionInfo.isGroupChat(), 0, str, conversationId, getSource(), this.nextCursor, true), "associate_emoji", this.techMonitor);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        getDataRepository().bl1(getDataListener());
        InterfaceC1742080vKF interfaceC1742080vKF = this.emojiTabChangeListener;
        if (interfaceC1742080vKF != null) {
            if (C01G3.LIZ(6)) {
                IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
                if (iEmojiChoosePanel != null) {
                    iEmojiChoosePanel.LIZLLL(interfaceC1742080vKF);
                }
            } else {
                IEmojiChoosePanel emojiChoosePanel = getPanelApi().getEmojiChoosePanel();
                if (emojiChoosePanel != null) {
                    emojiChoosePanel.LIZLLL(interfaceC1742080vKF);
                }
            }
        }
        QmiHandler.removeMessages2(getHandler(), 2);
        QmiHandler.removeMessages2(getHandler(), 3);
    }

    private final boolean isGifSearchEnabled() {
        Integer show = C01Z8.LIZIZ.LIZ.getImAssociativeEmoticonAll().getShow();
        if (show != null && show.intValue() == 1) {
            if (!C1754050vdY.LJ().LJII("key_enable_rec_emoticon")) {
                IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "disabled by user settings", null);
                return false;
            }
            if (this.sessionInfo.isAuthorSupporterChat() && !C1709030uSw.LIZLLL()) {
                IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "disabled by author support", null);
                return false;
            }
            if (this.sessionInfo.isStrangerChat()) {
                IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "disabled by stranger chat", null);
                return false;
            }
            if ((C195500iM.LIZ & 1) != 1 || !C1719030uj4.LIZLLL(this.sessionInfo)) {
                return true;
            }
            IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "disabled by stranger chat", null);
            return false;
        }
        IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "disabled by settings", null);
        return false;
    }

    private final void observeInputApi() {
        LiveData liveDataLIZIZ;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "observeInputApi -1 ", null);
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiLogic.observeInputApi.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1717500ugb) obj).LIZ;
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514590Jzy(new ALambdaS918S0100000_34(this, 204)));
                return;
            }
            return;
        }
        IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "observeInputApi -2 ", null);
        getInputApi().addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0v97
            @Override // X.InterfaceC1717710ugw
            public final boolean Ye() {
                return true;
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // X.InterfaceC1717710ugw
            /* renamed from: if */
            public final void mo21if() {
            }

            @Override // X.InterfaceC1717710ugw
            public final boolean wL() {
                return false;
            }

            @Override // X.InterfaceC1717710ugw
            public final String wj() {
                return "AutoEmojiLogic";
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                MsgEditServiceLogic msgEditServiceLogic;
                String string;
                String string2;
                MessageEditManager messageEditManagerLJIILLIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTextChanged: ");
                sb.append((Object) charSequence);
                sb.append(", isCurPanelEnable=");
                sb.append(this.a.isCurPanelEnable);
                IMLog.LIZ(StringBuilderCache.release(sb));
                if (this.a.needAvoidRef() || ((msgEditServiceLogic = this.a.getMsgEditServiceLogic()) != null && (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) != null && messageEditManagerLJIILLIIL.LJ() != null)) {
                    this.a.closePanelAndResetData();
                    return;
                }
                C1735370v9Q techMonitor = this.a.getTechMonitor();
                if (charSequence != null) {
                    string = charSequence.toString();
                } else {
                    string = null;
                }
                techMonitor.LIZJ(string);
                if (charSequence != null && charSequence.length() != 0) {
                    String string3 = StringsKt__StringsKt.trim((CharSequence) charSequence.toString()).toString();
                    String str = this.a.searchKey;
                    if (str != null) {
                        string2 = StringsKt__StringsKt.trim((CharSequence) str).toString();
                    } else {
                        string2 = null;
                    }
                    boolean zAreEqual = true ^ Intrinsics.areEqual(string3, string2);
                    IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "observeInputApi -2 --02", null);
                    if (charSequence.length() <= ImAutoSearchSettings.LIZ()) {
                        AutoEmojiLogic autoEmojiLogic = this.a;
                        if (autoEmojiLogic.isCurPanelEnable) {
                            if (zAreEqual) {
                                autoEmojiLogic.getReplaceDataEvent().setValue(charSequence.toString());
                            }
                            this.a.refreshGif(charSequence.toString());
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.a.closePanelAndResetData();
            }
        });
    }

    private final void observePanelApi() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0v9A
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                IEmojiChoosePanel emojiChoosePanel;
                AbsEmoticonPage absEmoticonPageLJIIJ;
                boolean z = false;
                if (i == -2) {
                    AutoEmojiLogic autoEmojiLogic = this.a;
                    autoEmojiLogic.isCurPanelEnable = true;
                    autoEmojiLogic.tryRefreshGif("panelChange1");
                    return;
                }
                AutoEmojiLogic autoEmojiLogic2 = this.a;
                if (i == 1 && (emojiChoosePanel = autoEmojiLogic2.getPanelApi().getEmojiChoosePanel()) != null && (absEmoticonPageLJIIJ = emojiChoosePanel.LJIIJ()) != null && absEmoticonPageLJIIJ.LIZIZ() == 1) {
                    z = true;
                }
                autoEmojiLogic2.isCurPanelEnable = z;
                AutoEmojiLogic autoEmojiLogic3 = this.a;
                if (autoEmojiLogic3.isCurPanelEnable) {
                    autoEmojiLogic3.tryRefreshGif("panelChange2");
                } else {
                    autoEmojiLogic3.requestCheckPriority();
                }
            }
        });
        if (getPanelApi().getPanelType() == -2) {
            this.isCurPanelEnable = true;
        }
        InterfaceC1742080vKF interfaceC1742080vKF = new InterfaceC1742080vKF() { // from class: X.0v99
            @Override // X.InterfaceC1742080vKF
            public final void LIZ(boolean z, AbsEmoticonPage toType) {
                Intrinsics.checkNotNullParameter(toType, "toType");
                int panelType = this.LIZ.getPanelApi().getPanelType();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getEmojiChoosePanel-onTabChange manualDragging=");
                sb.append(z);
                sb.append(",toType=");
                sb.append(toType);
                sb.append(",panelType=");
                sb.append(panelType);
                IMLog.LIZ(StringBuilderCache.release(sb));
                boolean z2 = false;
                if (toType.LIZIZ() != 1) {
                    AutoEmojiLogic autoEmojiLogic = this.LIZ;
                    autoEmojiLogic.isCurPanelEnable = false;
                    autoEmojiLogic.requestCheckPriority();
                } else {
                    AutoEmojiLogic autoEmojiLogic2 = this.LIZ;
                    if (1 == panelType) {
                        z2 = true;
                    }
                    autoEmojiLogic2.isCurPanelEnable = z2;
                    autoEmojiLogic2.tryRefreshGif("emojiTabChanged");
                }
            }
        };
        if (ImEnterChatRipsOptExp.LIZ()) {
            getPanelApi().registerTabChangeListener(interfaceC1742080vKF);
        } else {
            IEmojiChoosePanel emojiChoosePanel = getPanelApi().getEmojiChoosePanel();
            this.emojiChoosePanel = emojiChoosePanel;
            if (emojiChoosePanel != null) {
                emojiChoosePanel.registerTabChangeListener(interfaceC1742080vKF);
            }
        }
        this.emojiTabChangeListener = interfaceC1742080vKF;
        getPanelApi().getSendEmojiEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514590Jzy(new ALambdaS918S0100000_34(this, 205)));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isShowWhenKeyboardPop() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.sessionInfo
            int r0 = r0.getChatType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp.LIZ(r0)
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi r0 = r4.getDrawerApi()
            androidx.lifecycle.LiveData r0 = r0.getExposureState()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r0.getValue()
            X.0ugb r0 = (X.C1717500ugb) r0
            if (r0 == 0) goto L4e
            java.lang.String r1 = r0.LIZ
        L24:
            r3 = 0
            r2 = 1
            if (r1 == 0) goto L50
            int r0 = r1.length()
            if (r0 == 0) goto L50
            boolean r0 = r4.needAvoidRef()
            if (r0 != 0) goto L50
            int r1 = r1.length()
            int r0 = com.ss.android.ugc.aweme.im.abtest.ImAutoSearchSettings.LIZ()
            if (r1 > r0) goto L50
            return r2
        L3f:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi r0 = r4.getInputApi()
            android.text.Editable r0 = r0.getEditText()
            if (r0 == 0) goto L4e
            java.lang.String r1 = r0.toString()
            goto L24
        L4e:
            r1 = 0
            goto L24
        L50:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiLogic.isShowWhenKeyboardPop():boolean");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AutoEmojiLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AutoEmojiLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AutoEmojiLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AutoEmojiLogic.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AutoEmojiLogic.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AutoEmojiLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AutoEmojiLogic.class, "groupAtApi", "getGroupAtApi()Lcom/ss/android/ugc/aweme/im/group/api/rips/GroupAtApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AutoEmojiLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AutoEmojiLogic.class, "gifRecomReplyApi", "getGifRecomReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/gifreply/GifRecomReplyApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
        Companion = new C1718850uim();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public int checkPriorityState() {
        int editTextLength;
        C1717500ugb value;
        C1717500ugb value2;
        String str;
        boolean z;
        IEmojiChoosePanel emojiChoosePanel;
        AbsEmoticonPage absEmoticonPageLJIIJ;
        String strValueOf = null;
        if (C1719030uj4.LIZLLL(this.sessionInfo)) {
            IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "isStrangerBlockSearchEmoji", null);
            return 0;
        }
        if (this.needHide) {
            this.needHide = false;
            return 0;
        }
        if (!isGifSearchEnabled()) {
            return 0;
        }
        int panelType = getPanelApi().getPanelType();
        if (panelType != -2) {
            if (panelType == 1 && (emojiChoosePanel = getPanelApi().getEmojiChoosePanel()) != null && (absEmoticonPageLJIIJ = emojiChoosePanel.LJIIJ()) != null && absEmoticonPageLJIIJ.LIZIZ() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (0 == 0 && !z) {
                return 0;
            }
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (value2 = exposureState.getValue()) != null && (str = value2.LIZ) != null) {
                editTextLength = str.length();
            } else {
                editTextLength = 0;
            }
        } else {
            editTextLength = getInputApi().getEditTextLength();
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
            if (exposureState2 != null && (value = exposureState2.getValue()) != null) {
                strValueOf = value.LIZ;
            }
        } else {
            strValueOf = String.valueOf(getInputApi().getEditText());
        }
        if (editTextLength == 0 || editTextLength > ImAutoSearchSettings.LIZ() || needAvoidRef() || this.emojiList.isEmpty() || !Intrinsics.areEqual(strValueOf, this.searchKey)) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        if (isGifSearchEnabled()) {
            IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "onCreate -2 ", null);
            observeDataRepository();
            observeInputApi();
            observePanelApi();
            Map<String, UrlModel> map = C1735720v9z.LIZ;
            if (ImTextMergeEmojiExperiment.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1735720v9z.LIZIZ());
                sb.append("/SourceHanSansCN-Bold.ttf");
                if (!new File(StringBuilderCache.release(sb)).exists()) {
                    File file = new File(C1735720v9z.LIZIZ());
                    if (!file.exists()) {
                        file.mkdirs();
                    } else {
                        FileUtils.clearDir(C1735720v9z.LIZIZ());
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    IMLog.LIZIZ("GenerateEmojiHelper", "start download");
                    C1737480vCp c1737480vCp = new C1737480vCp();
                    c1737480vCp.LIZIZ = "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/SourceHanSansCN-Bold.zip";
                    StringBuilder sb2 = StringBuilderCache.get();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1737230vCQ.LIZIZ());
                    sb3.append("generate_emoji");
                    sb2.append(StringBuilderCache.release(sb3));
                    sb2.append("/unzip");
                    c1737480vCp.LIZJ = StringBuilderCache.release(sb2);
                    c1737480vCp.LIZLLL = "SourceHanSansCN-Bold.zip";
                    c1737480vCp.LJFF = true;
                    c1737480vCp.LJI = C1735720v9z.LIZIZ();
                    c1737480vCp.LJIIIIZZ = new InterfaceC1737520vCt() { // from class: X.0v98
                        @Override // X.InterfaceC1737520vCt
                        public final void unZipFailed() {
                            IMLog.i("GenerateEmojiHelper", "download fontFile unZipFailed");
                        }

                        @Override // X.InterfaceC1737520vCt
                        public final void unZipSucceed(String str) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("unZip Succeed time:");
                            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            sb4.append(' ');
                            IMLog.i("GenerateEmojiHelper", StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            Map<String, UrlModel> map2 = C1735720v9z.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(C1737230vCQ.LIZIZ());
                            sb7.append("generate_emoji");
                            sb6.append(StringBuilderCache.release(sb7));
                            sb6.append("/unzip");
                            sb5.append(StringBuilderCache.release(sb6));
                            sb5.append('/');
                            sb5.append("SourceHanSansCN-Bold.zip");
                            C0HQ8.LJII(StringBuilderCache.release(sb5));
                        }
                    };
                    EmojiServiceProxy.get().LJJIIJZLJL(c1737480vCp, "im_generate_emoji_font");
                }
                if (!C1735720v9z.LJ) {
                    HashMap<String, UrlModel> mapLJIJI = C1754050vdY.LJ().LJIJI();
                    if (mapLJIJI != null) {
                        C1735720v9z.LIZ.putAll(mapLJIJI);
                    }
                    HashMap<String, C0IQS> mapLIZIZ = C553310LgE.LIZIZ();
                    if (mapLIZIZ != null) {
                        C1735720v9z.LIZIZ.putAll(mapLIZIZ);
                    }
                    HashMap<String, String> mapLJIJ = C1754050vdY.LJ().LJIJ();
                    if (mapLJIJ != null) {
                        for (Map.Entry<String, String> entry : mapLJIJ.entrySet()) {
                            C1735720v9z.LIZLLL.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C1735720v9z.LJ = true;
                }
            }
        }
    }

    private final void observeDataRepository() {
        boolean z;
        boolean z2;
        getDataRepository().Yk1(getDataListener());
        AutoEmojiDataRepository dataRepository = getDataRepository();
        SessionInfo sessionInfo = this.sessionInfo;
        dataRepository.getClass();
        if ((((Number) ABAutoEmojiCacheExp.LIZ.getValue()).intValue() & 4) == 4) {
            int i = C195500iM.LIZ;
            if ((i & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableWarmUpOpt = ");
                if ((i & 4) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb.append(z2);
                IMLog.i("GifSearchViewModel", StringBuilderCache.release(sb));
            } else {
                Long lLIZIZ = ABAutoEmojiCacheSetting.LIZ().LIZIZ();
                Long lLIZ = ABAutoEmojiCacheSetting.LIZ().LIZ();
                if (lLIZIZ != null && lLIZ != null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    long jCurrentTimeMillis = (System.currentTimeMillis() - calendar.getTimeInMillis()) / 1000;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startTime:");
                    sb2.append(lLIZIZ);
                    sb2.append(", endTime:");
                    sb2.append(lLIZ);
                    sb2.append(", currentTime:");
                    sb2.append(jCurrentTimeMillis);
                    IMLog.LIZIZ("ABAutoEmojiCacheSetting", StringBuilderCache.release(sb2));
                    if (lLIZ.longValue() < lLIZIZ.longValue() ? jCurrentTimeMillis >= lLIZIZ.longValue() || jCurrentTimeMillis <= lLIZ.longValue() : lLIZIZ.longValue() <= jCurrentTimeMillis && jCurrentTimeMillis <= lLIZ.longValue()) {
                        IMLog.i("GifSearchViewModel", "current in black time range, skip warmup");
                        return;
                    }
                }
                if (ABAutoEmojiCacheSetting.LIZ().LJ() == 1) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null) {
                        return;
                    }
                    Object systemService = topActivity.getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    if (memoryInfo.lowMemory) {
                        IMLog.i("GifSearchViewModel", "current in low memory, skip warmup");
                        return;
                    }
                }
                if (ABAutoEmojiCacheSetting.LIZ().LJFF() == 1 && PlatformAbility.LIZIZ.getApplication().isPerformancePoor()) {
                    IMLog.i("GifSearchViewModel", "current in low phone, skip warmup");
                    return;
                }
            }
            AutoEmojiCacheManager autoEmojiCacheManager = (AutoEmojiCacheManager) dataRepository.d.getValue();
            if (autoEmojiCacheManager != null) {
                IMLog.LIZIZ("AutoEmojiCache", "tryWarmup");
                BuildersKt__Builders_commonKt.launch$default(autoEmojiCacheManager.LIZ, null, null, new AutoEmojiCacheManager$tryWarmup$1(sessionInfo, autoEmojiCacheManager, false, null), 3, null);
            }
        }
    }

    public final void setClickStickerBean(C1734760v8R c1734760v8R) {
        this.clickStickerBean = c1734760v8R;
    }

    public final void setEmojiTabChangeListener(InterfaceC1742080vKF interfaceC1742080vKF) {
        this.emojiTabChangeListener = interfaceC1742080vKF;
    }

    public final void setNeedHide(boolean z) {
        this.needHide = z;
    }

    public final void setNeedRefresh(boolean z) {
        this.needRefresh = z;
    }

    public final void setItemShowBobSet(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemShowBobSet = list;
    }

    private final int getRefreshDelayTime(int i) {
        int delayOld = getDelayOld(i);
        this.lastInputTimeMillis = System.currentTimeMillis();
        this.lastInputSize = i;
        return delayOld;
    }

    private final int getTiming(String str) {
        if (str.length() > this.lastInputSize) {
            return 1;
        }
        if (str.length() < this.lastInputSize) {
            return 2;
        }
        return 0;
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

    private final int getDelayOld(int i) {
        int i2 = this.lastInputSize;
        if (i < i2) {
            if (i2 - i > 1) {
                return 0;
            }
            return 100;
        }
        if (i - i2 > 1 || ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            return 0;
        }
        return 10;
    }

    private final boolean checkIfNeedRequestGif(String str) {
        if ((C195500iM.LIZ & 1) != 1) {
            return true;
        }
        if (this.sessionInfo.isGroupChat() && getGroupAtApi().isShowing()) {
            IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "cant request gif cause group-at-panel is showing", null);
            return false;
        }
        if (!((Boolean) ImInputContainsATSettings.LIZ.getValue()).booleanValue() || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.AUTO_EMOJI, "cant request gif cause request contains @", null);
        return false;
    }

    public final void refreshGif(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshGif:");
        sb.append(str);
        IMLog.e("GhostAutoEmojiLogic", StringBuilderCache.release(sb));
        if (!checkIfNeedRequestGif(str)) {
            return;
        }
        int timing = getTiming(str);
        long refreshDelayTime = getRefreshDelayTime(str.length());
        if (refreshDelayTime == 0) {
            IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "refreshGif -1 ", null);
            QmiHandler.removeMessages2(getHandler(), 2);
            C551910Ldy c551910LdyLIZ = C0M7Q.LIZ(this.sessionInfo.isGroupChat(), Integer.valueOf(timing), str, this.sessionInfo.getConversationId(), getSource(), 0, false);
            c551910LdyLIZ.LJII = false;
            getDataRepository().Zk1(c551910LdyLIZ, "associate_emoji", this.techMonitor);
            return;
        }
        IMLog2.LIZ(IMModuleTag.AUTO_EMOJI, "refreshGif -2 ", null);
        Message message = new Message();
        message.what = 2;
        message.obj = new C1355800lHD(str, timing);
        QmiHandler.removeMessages2(getHandler(), 2);
        getHandler().sendMessageDelayed(message, refreshDelayTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryRefreshGif(String str) {
        String string;
        MessageEditManager messageEditManagerLJIILLIIL;
        C1717500ugb value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRefreshGif,source=");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!this.isCurPanelEnable) {
            return;
        }
        C1735280v9H c1735280v9H = (C1735280v9H) getState();
        if (c1735280v9H != null && c1735280v9H.a && !this.needRefresh) {
            return;
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (value = exposureState.getValue()) != null) {
                string = value.LIZ;
            } else {
                return;
            }
        } else {
            Editable editText = getInputApi().getEditText();
            if (editText == null) {
                return;
            } else {
                string = editText.toString();
            }
        }
        if (string != null && string.length() != 0 && !needAvoidRef()) {
            MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
            if ((msgEditServiceLogic == null || (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) == null || messageEditManagerLJIILLIIL.LJ() == null) && string.length() <= ImAutoSearchSettings.LIZ()) {
                this.techMonitor.LIZJ(string);
                refreshGif(string);
            }
        }
    }

    public final void onEmojiShow(C1734760v8R c1734760v8R, int i) {
        logEmojiShow(c1734760v8R, i);
    }

    private final void setDelayTask(long j, C1735270v9G c1735270v9G) {
        IMModuleTag iMModuleTag = IMModuleTag.AUTO_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDelayTask, ");
        sb.append(j);
        sb.append(", keyword=");
        sb.append(c1735270v9G.LIZJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (IMExtensionsKt.isNonNullOrEmpty(this.searchKey) && Intrinsics.areEqual(c1735270v9G.LIZJ, this.searchKey) && (!this.emojiList.isEmpty())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not post keyword=");
            sb2.append(c1735270v9G.LIZJ);
            sb2.append(", emojiList isNotEmpty");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return;
        }
        QmiHandler.removeMessages2(getHandler(), 3);
        Message message = new Message();
        message.what = 3;
        message.obj = c1735270v9G;
        getHandler().sendMessageDelayed(message, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiLogic(InjectionAware injectionAware, C1718860uin c1718860uin) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.autoEmojiConfig = c1718860uin;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.draftApi = (DraftServiceManager) getInjectionAware().LIZ(DraftServiceManager.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.groupAtApi$delegate = getInjectionAware().LJIIIZ(this, GroupAtApi.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.gifRecomReplyApi$delegate = getInjectionAware().LJI(this, GifRecomReplyApi.class, null);
        this.emojiList = new ArrayList();
        this.fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        this.dataRepository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 239));
        this.handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, ReportExperiment.MASK_REPORT));
        this.techMonitor = new C1735370v9Q();
        this.dataChangeEvent = new MutableLiveData<>();
        this.replaceDataEvent = new MutableLiveData<>();
        this.itemShowBobSet = new ArrayList();
        this.dataListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 238));
    }

    private final void logEmojiShow(C1734760v8R c1734760v8R, int i) {
        Emoji emojiLIZIZ;
        String str;
        String str2;
        if (c1734760v8R != null && (emojiLIZIZ = C1734420v7t.LIZIZ(c1734760v8R)) != null) {
            if (!isItemCanMobShow(c1734760v8R)) {
                IMLog iMLog = IMLog.LIZ;
                return;
            }
            C1739040vFL c1739040vFL = new C1739040vFL();
            if (!this.sessionInfo.getFromHalfScreen()) {
                str = "chat";
            } else {
                str = "chat_half";
            }
            c1739040vFL.LIZ.LIZ = str;
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LJJIFFI = "auto";
            c1739000vFH.LIZLLL = "auto";
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emojiLIZIZ.getStickerType())));
            c1739040vFL.LIZ.LJIILLIIL = "chat";
            SessionInfo sessionInfo = this.sessionInfo;
            String str3 = "";
            if (sessionInfo.isSingleChat()) {
                str2 = "private";
            } else if (!sessionInfo.isGroupChat()) {
                str2 = "";
            } else {
                str2 = "group";
            }
            c1739040vFL.LIZ.LJIIJ = str2;
            c1739040vFL.LIZ.LJIIIIZZ = this.sessionInfo.getConversationId();
            String str4 = c1734760v8R.LJIIL;
            if (str4 != null) {
                str3 = str4;
            }
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LJIJJ = str3;
            c1739000vFH2.LJJI = false;
            c1739000vFH2.LJJII = c1734760v8R.LJIIZILJ;
            c1739000vFH2.LJ = "auto";
            int iHashCode = c1734760v8R.hashCode();
            BaseEmoji baseEmoji = new BaseEmoji();
            baseEmoji.LIZLLL = emojiLIZIZ;
            EmojiBusinessMobHelper.LJIIJ(-1, c1739000vFH2, iHashCode, baseEmoji, i, true, false, false, 128);
        }
    }

    public final void onEmojiClick(C1734760v8R c1734760v8R, int i, List<C1734760v8R> list) {
        String str;
        if (c1734760v8R == null) {
            return;
        }
        this.clickStickerBean = c1734760v8R;
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        getPanelApi().sendSearchGif(c1734760v8R, true, "auto", map);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            getDrawerApi().clearInputMayHint(null);
            getRefMsgApi().tryClearRefMsg();
            getQuickReplyApi().tryClearQuickReply();
            DraftServiceManager draftServiceManager = this.draftApi;
            if (draftServiceManager != null) {
                draftServiceManager.clear();
            }
        } else {
            getInputApi().clearText();
            getInputApi().tryClearRefMsg();
        }
        boolean z = AutoEmojiCacheManager.LIZIZ;
        if ((((Number) ABAutoEmojiCacheExp.LIZ.getValue()).intValue() & 1) == 1 && (str = c1734760v8R.LJIIL) != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AutoEmojiCacheManager$Companion$recordClick$1(str, null), 2, null);
        }
        logSearchGifClick(c1734760v8R, i, list);
    }

    private final void logSearchGifClick(C1734760v8R c1734760v8R, int i, List<C1734760v8R> list) {
        String strValueOf;
        Integer num;
        if (c1734760v8R == null) {
            return;
        }
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        String conversationId = this.sessionInfo.getConversationId();
        if (this.sessionInfo.isGroupChat()) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(C1754620veT.LJ(conversationId));
        }
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            Iterator<C1734760v8R> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next().LIZLLL());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (TextUtils.isEmpty(sb)) {
                sb.append("null");
            } else {
                sb.substring(0, sb.length() - 1);
            }
        } else {
            sb.append("null");
        }
        if (c1734760v8R.LJIIL()) {
            num = 0;
        } else {
            num = null;
        }
        String str = c1734760v8R.LJIIZILJ;
        String str2 = c1734760v8R.LJIIL;
        String string = sb.toString();
        String strLIZLLL = c1734760v8R.LIZLLL();
        int i2 = c1734760v8R.LJIILIIL;
        int i3 = c1734760v8R.LJIILLIIL;
        HashMap map = new HashMap();
        map.put("is_from_cache", String.valueOf(c1734760v8R.LJIJ));
        HashMap map2 = new HashMap();
        String strLIZJ = c1734760v8R.LIZJ();
        String strLIZIZ = c1734760v8R.LIZIZ();
        map2.put("conversation_id", conversationId);
        map2.put("to_user_id", strValueOf);
        map2.put("from_user_id", strLIZ);
        map2.put("search_log_id", str);
        map2.put("search_query", str2);
        map2.put("emoji_show", string);
        map2.put("emoji_click", strLIZLLL);
        map2.put("query_index", String.valueOf(i2));
        map2.put("click_index", String.valueOf(i));
        map2.put("emoji_type", strLIZJ);
        map2.put("emoji_name", strLIZIZ);
        if (num != null) {
            map2.put("is_combine_avatar", String.valueOf(num));
        }
        map2.put("timing", String.valueOf(i3));
        map2.put("is_from_cache", map.get("is_from_cache"));
        C1866710yZG.LJFF("auto_emoji_click", map2);
    }
}
