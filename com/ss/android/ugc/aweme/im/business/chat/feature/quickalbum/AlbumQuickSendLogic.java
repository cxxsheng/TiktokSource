package com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum;

import X.C0K0V;
import X.C0KKP;
import X.C0M1H;
import X.C0M6J;
import X.C0M7B;
import X.C0M7E;
import X.C0M7G;
import X.C0M7I;
import X.C0M7P;
import X.C1717080ufv;
import X.C1717500ugb;
import X.C1721670unK;
import X.C1724530urw;
import X.C1728150uxm;
import X.C1728160uxn;
import X.C1728170uxo;
import X.C1728520uyN;
import X.C1738890vF6;
import X.C1744080vNT;
import X.C1745440vPf;
import X.C1848800y6N;
import X.C1866920yZb;
import X.C525180Kbx;
import X.C560550Lru;
import X.C566920M5f;
import X.C908420Zdd;
import X.C908440Zdf;
import X.InterfaceC1717710ugw;
import X.InterfaceC1728130uxk;
import X.InterfaceC1734660v8H;
import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABFixQuickAlbumChange;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImFixLeakSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.EasyAlbumMediaLoader;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.ToolsAlbumFastLoader;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.event.IMEditMediaEvent;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class AlbumQuickSendLogic extends BasicRipsLogic<C1728150uxm> implements AlbumQuickSendApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1728170uxo Companion;
    public boolean closing;
    public MediaModel currentEditModel;
    public final ReadOnlyProperty drawerApi$delegate;
    public final Lazy editStartId$delegate;
    public final C1728160uxn fastAlbumDataSourceDelegate;
    public final ReadOnlyProperty gifRecomReplyApi$delegate;
    public boolean hasMultiPanelOpen;
    public final ReadOnlyProperty inputApi$delegate;
    public final ReadOnlyProperty inputTipsApi$delegate;
    public boolean isFirstLoad;
    public final boolean isSilent;
    public final List<String> lastSelectImageList;
    public final MutableLiveData<List<MediaModel>> liveDataSelectedImage;
    public final MediaChooseViewModel2 mediaChooseViewModel;
    public final ReadOnlyProperty onlySeeOnceApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final InputPanelParams params;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refApi$delegate;
    public final MutableLiveData<Unit> refreshAllEvent;
    public final C908440Zdf<Integer> scrollToPositionEvent;
    public final Lazy selectImageObserver$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public LiveData<List<MediaModel>> exposeState() {
        return this.liveDataSelectedImage;
    }

    public final C1728160uxn getFastAlbumDataSourceDelegate() {
        return this.fastAlbumDataSourceDelegate;
    }

    public final MediaChooseViewModel2 getMediaChooseViewModel() {
        return this.mediaChooseViewModel;
    }

    public final MutableLiveData<Unit> getRefreshAllEvent() {
        return this.refreshAllEvent;
    }

    public final C908440Zdf<Integer> getScrollToPositionEvent() {
        return this.scrollToPositionEvent;
    }

    public final void handleOnHeightChanged() {
        getInputTipsApi().handleTipsHeightChanged();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public boolean isSendRaw() {
        return this.mediaChooseViewModel.h;
    }

    private final String getEditStartId() {
        return (String) this.editStartId$delegate.getValue();
    }

    private final GifRecomReplyApi getGifRecomReplyApi() {
        return (GifRecomReplyApi) this.gifRecomReplyApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final InputTipsApi getInputTipsApi() {
        return (InputTipsApi) this.inputTipsApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final OnlySeeOnceServiceLogic getOnlySeeOnceApi() {
        return (OnlySeeOnceServiceLogic) this.onlySeeOnceApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[7]);
    }

    private final RefMsgApi getRefApi() {
        return (RefMsgApi) this.refApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final Observer<List<MediaModel>> getSelectImageObserver() {
        return (Observer) this.selectImageObserver$delegate.getValue();
    }

    private final void resetAfterSend() {
        this.mediaChooseViewModel.ul1().setValue(new ArrayList());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void forceClose() {
        if (this.hasMultiPanelOpen) {
            onMultiPanelClose(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void forceEndAnima() {
        setState(AFLambdaS392S0000000_34.get$arr$(101));
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1728130uxk interfaceC1728130uxk = this.fastAlbumDataSourceDelegate.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.onDestroy();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        InterfaceC1728130uxk interfaceC1728130uxk = this.fastAlbumDataSourceDelegate.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.onResume();
        }
    }

    private final Map<String, String> msgResponseParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1724530urw.LIZ(this.params.LIZ, linkedHashMap);
        linkedHashMap.put("content_source", "upload");
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observePanelState();
        observeInputState();
        EventBusWrapper.register(this);
        InterfaceC1728130uxk interfaceC1728130uxk = this.fastAlbumDataSourceDelegate.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.onCreate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic$loadFastAlbumData$2] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic$loadFastAlbumData$1] */
    private final void loadFastAlbumData() {
        IMLog.LIZIZ("AlbumQuickSend", "load album start ");
        this.isFirstLoad = true;
        boolean zIsConsultChat = true ^ this.params.LIZ.isConsultChat();
        C1728160uxn c1728160uxn = this.fastAlbumDataSourceDelegate;
        ?? r2 = new C0M7B() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic.loadFastAlbumData.1
            @Override // X.C0M7B
            public final void LIZ(Cursor cursor) {
                int count;
                if (cursor == null) {
                    return;
                }
                AlbumQuickSendLogic albumQuickSendLogic = AlbumQuickSendLogic.this;
                if (albumQuickSendLogic.hasMultiPanelOpen && !albumQuickSendLogic.closing) {
                    if (!cursor.isClosed()) {
                        count = cursor.getCount();
                    } else {
                        count = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load album cursor finish ");
                    sb.append(count);
                    IMLog.LIZIZ("AlbumQuickSend", StringBuilderCache.release(sb));
                    if (count > 0) {
                        AlbumQuickSendLogic.this.postState(new ALambdaS918S0100000_34(cursor, 397));
                        AlbumQuickSendLogic albumQuickSendLogic2 = AlbumQuickSendLogic.this;
                        if (albumQuickSendLogic2.isFirstLoad) {
                            albumQuickSendLogic2.isFirstLoad = false;
                            AlbumQuickSendLogic.this.recoveryLastSelectInfo(MediaChooseHelper.LIZ(cursor, MediaChooseHelper.LIZ));
                        }
                    }
                }
            }
        };
        ?? r1 = new C0M7E() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic.loadFastAlbumData.2
            @Override // X.C0M7E
            public final void LIZ(List<MediaModel> list) {
                AlbumQuickSendLogic albumQuickSendLogic = AlbumQuickSendLogic.this;
                if (albumQuickSendLogic.hasMultiPanelOpen && !albumQuickSendLogic.closing) {
                    int size = list.size();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadCallback size ");
                    sb.append(Integer.valueOf(list.size()));
                    sb.append(' ');
                    C566920M5f.LIZ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load album list finish ");
                    sb2.append(size);
                    IMLog.LIZIZ("AlbumQuickSend", StringBuilderCache.release(sb2));
                    if (size > 0) {
                        AlbumQuickSendLogic.this.postState(new ALambdaS918S0100000_34(list, (List<C1721670unK>) 398));
                        AlbumQuickSendLogic albumQuickSendLogic2 = AlbumQuickSendLogic.this;
                        if (albumQuickSendLogic2.isFirstLoad) {
                            albumQuickSendLogic2.isFirstLoad = false;
                            albumQuickSendLogic2.recoveryLastSelectInfo(list);
                        }
                    }
                }
            }
        };
        c1728160uxn.getClass();
        InterfaceC1728130uxk interfaceC1728130uxk = c1728160uxn.LIZ;
        if (interfaceC1728130uxk != 0) {
            interfaceC1728130uxk.ug(r2, r1, zIsConsultChat);
        }
    }

    private final void observePanelState() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uxj
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                boolean z;
                Editable editText;
                if (!ImInputDrawerExp.LIZ(Integer.valueOf(this.a.params.LIZ.getChatType())) ? this.a.getInputApi().getEditTextLength() == 0 : !((editText = this.a.getDrawerApi().getEditText()) != null && editText.length() != 0)) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 2) {
                    AlbumQuickSendLogic albumQuickSendLogic = this.a;
                    if (!albumQuickSendLogic.hasMultiPanelOpen && z) {
                        InputPanelParams inputPanelParams = albumQuickSendLogic.params;
                        Context context = (Context) albumQuickSendLogic.getInjectionAware().get(Context.class, null);
                        PhotoPermissionChecker.newInstance().getClass();
                        if (PhotoPermissionChecker.LJ() && !C1712660uYn.LIZ(inputPanelParams, context)) {
                            this.a.onMultiPanelOpen();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    return;
                }
                AlbumQuickSendLogic albumQuickSendLogic2 = this.a;
                if (!albumQuickSendLogic2.hasMultiPanelOpen) {
                    return;
                }
                AlbumQuickSendLogic.onMultiPanelClose$default(albumQuickSendLogic2, false, 1, null);
            }
        });
        this.mediaChooseViewModel.q.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0V(new ALambdaS918S0100000_34(this, 401)));
    }

    private final void mediaSendMob() {
        int size;
        List<MediaModel> value = this.mediaChooseViewModel.ul1().getValue();
        Set<MediaModel> set = this.mediaChooseViewModel.f10536t;
        int size2 = 0;
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        int size3 = set.size();
        if (value != null) {
            size2 = value.size();
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCnt ");
        sb.append(size);
        sb.append(" unChooseCnt ");
        sb.append(size3);
        sb.append(" chooseCnt ");
        sb.append(size2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String str = C1848800y6N.LIZ;
        C1848800y6N.LLIIJLIL(size, "fast_album", size3, size2, value);
        this.mediaChooseViewModel.f10536t.clear();
    }

    private final void observeInputState() {
        LiveData liveDataLIZIZ;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
            LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
            if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic.observeInputState.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1717500ugb) obj).LIZ;
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0V(new ALambdaS918S0100000_34(this, 399)));
                return;
            }
            return;
        }
        getInputApi().addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0uxl
            @Override // X.InterfaceC1717710ugw
            public final boolean Ye() {
                return false;
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // X.InterfaceC1717710ugw
            /* renamed from: if */
            public final void mo21if() {
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // X.InterfaceC1717710ugw
            public final boolean wL() {
                return true;
            }

            @Override // X.InterfaceC1717710ugw
            public final String wj() {
                return "AlbumQuickSendLogic";
            }

            @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null && editable.length() != 0) {
                    AlbumQuickSendLogic albumQuickSendLogic = this.a;
                    if (albumQuickSendLogic.hasMultiPanelOpen) {
                        AlbumQuickSendLogic.onMultiPanelClose$default(albumQuickSendLogic, false, 1, null);
                    }
                }
            }
        });
    }

    public final void hideFinished() {
        this.closing = false;
        this.hasMultiPanelOpen = false;
        this.mediaChooseViewModel.ul1().removeObserver(getSelectImageObserver());
        InterfaceC1728130uxk interfaceC1728130uxk = this.fastAlbumDataSourceDelegate.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.vg();
        }
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
            this.liveDataSelectedImage.setValue(this.mediaChooseViewModel.ul1().getValue());
        } else {
            getInputApi().setSelectedImage(this.mediaChooseViewModel.ul1().getValue());
        }
    }

    public final void onMultiPanelOpen() {
        this.mediaChooseViewModel.f.setStartClickTime(System.currentTimeMillis());
        MediaChooseViewModel2 mediaChooseViewModel2 = this.mediaChooseViewModel;
        mediaChooseViewModel2.i = true;
        this.hasMultiPanelOpen = true;
        mediaChooseViewModel2.ul1().removeObserver(getSelectImageObserver());
        this.mediaChooseViewModel.ul1().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getSelectImageObserver());
        loadFastAlbumData();
        GifRecomReplyApi gifRecomReplyApi = getGifRecomReplyApi();
        if (gifRecomReplyApi != null) {
            gifRecomReplyApi.closePanel(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0uxo] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumQuickSendLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "inputTipsApi", "getInputTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/InputTipsApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "gifRecomReplyApi", "getGifRecomReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/emojihorizontal/gifreply/GifRecomReplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "onlySeeOnceApi", "getOnlySeeOnceApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OnlySeeOnceServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "refApi", "getRefApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AlbumQuickSendLogic.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        Companion = new Object() { // from class: X.0uxo
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void enterEditPage() {
        List<MediaModel> value = this.mediaChooseViewModel.ul1().getValue();
        if (value == null) {
            return;
        }
        List listLIZ = C0M7P.LIZ(value);
        if (listLIZ.isEmpty()) {
            return;
        }
        this.currentEditModel = (MediaModel) listLIZ.get(0);
        if (listLIZ.size() == 1) {
            String conversationId = this.params.LIZ.getConversationId();
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(this, conversationId, linkScene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.params.LIZ.getConversationId());
            sb.append("_edit");
            C1744080vNT.LJIIJ(this, StringBuilderCache.release(sb), linkScene);
            C0M7I.LIZIZ((Activity) getInjectionAware().get(Activity.class, null), (MediaModel) listLIZ.get(0), 1, this.params.LIZ.getConversationId(), "message_top_bar", getEditStartId());
            return;
        }
        String conversationId2 = this.params.LIZ.getConversationId();
        LinkScene linkScene2 = LinkScene.UPLOAD;
        C1744080vNT.LIZ(this, conversationId2, linkScene2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.params.LIZ.getConversationId());
        sb2.append("_edit");
        C1744080vNT.LJIIJ(this, StringBuilderCache.release(sb2), linkScene2);
        C0M7I.LIZIZ((Activity) getInjectionAware().get(Activity.class, null), (MediaModel) listLIZ.get(0), 2, this.params.LIZ.getConversationId(), "message_top_bar", getEditStartId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void setSendRaw(boolean z) {
        this.mediaChooseViewModel.h = z;
    }

    public final String getMediaFilePath(MediaModel mediaModel) {
        MediaHelper.INSTANCE.getClass();
        return MediaHelper.LJ(mediaModel);
    }

    private final void onMultiPanelClose(boolean z) {
        this.closing = true;
        postState(new ALambdaS41S0010000_34(z, 7));
        InterfaceC1728130uxk interfaceC1728130uxk = this.fastAlbumDataSourceDelegate.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.tg();
        }
        this.mediaChooseViewModel.v.clear();
    }

    private final void updateEditDataInner(Object obj) {
        MediaModel mediaModel;
        boolean zLJIIIZ = C0M7I.LJIIIZ(this.currentEditModel, obj);
        if (obj != null && (mediaModel = this.currentEditModel) != null) {
            this.mediaChooseViewModel.Dl1(mediaModel.getId(), obj);
        }
        if (zLJIIIZ) {
            this.refreshAllEvent.setValue(Unit.INSTANCE);
        }
    }

    private final void updateModelThenRefresh(ImEditOutData imEditOutData) {
        if (imEditOutData != null) {
            C1728520uyN.LIZ.getClass();
            C1728520uyN.LIZLLL(imEditOutData);
            updateEditDataInner(C1738890vF6.LIZIZ(imEditOutData));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMAlbumPartPermissionEvent(C0M7G event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C566920M5f.LIZ("onIMAlbumPartPermissionEvent start");
        List<MediaModel> value = this.mediaChooseViewModel.ul1().getValue();
        if (value != null) {
            value.clear();
        }
        loadFastAlbumData();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImMediaChangeEvent(C0M1H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mediaChooseViewModel.f.setStartClickTime(System.currentTimeMillis());
        C1728160uxn c1728160uxn = this.fastAlbumDataSourceDelegate;
        Uri uri = event.LIZ;
        InterfaceC1728130uxk interfaceC1728130uxk = c1728160uxn.LIZ;
        if (interfaceC1728130uxk != null) {
            interfaceC1728130uxk.sg(uri);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMBackToPreviewEvent(C0KKP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZJ, getEditStartId())) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onIMBackToPreviewEvent ");
            sb.append(event.LIZIZ);
            sb.append(", cid = ");
            sb.append(event.LIZ);
            IMLog.i("AlbumQuickSendLogic", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(event.LIZ, this.params.LIZ.getConversationId())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.params.LIZ.getConversationId());
                sb2.append("_edit");
                String strRelease = StringBuilderCache.release(sb2);
                LinkScene linkScene = LinkScene.UPLOAD;
                C1744080vNT.LJIIIZ(event, strRelease, linkScene);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.params.LIZ.getConversationId());
                sb3.append("_choose");
                C1744080vNT.LJIIJ(event, StringBuilderCache.release(sb3), linkScene);
                updateModelThenRefresh(event.LIZIZ);
                Cursor cursor = null;
                Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
                MediaChooseViewModel2 mediaChooseViewModel2 = this.mediaChooseViewModel;
                MediaModel mediaModel = this.currentEditModel;
                C1728150uxm state = getState();
                if (state != null) {
                    cursor = state.a;
                }
                C0M7I.LIZLLL(activity, mediaChooseViewModel2, mediaModel, cursor, "edit_back", this.params.LIZ.getConversationId(), (ActivityResultLauncher) getInjectionAware().get(ActivityResultLauncher.class, "quick_album_launcher"), null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.quickalbum.alb2", "oimbactpre4e", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onIMBackToPreviewEvent error = ");
            sb4.append(e);
            IMLog.i("AlbumQuickSendLogic", StringBuilderCache.release(sb4));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMediaEditEvent(IMEditMediaEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            IMLog.i("AlbumQuickSendLogic", "onMediaEditEvent " + event.getConversationId() + ", " + event.getId() + ", " + event.getObj() + ", cid = " + this.params.LIZ.getConversationId());
            if (Intrinsics.areEqual(event.getConversationId(), this.params.LIZ.getConversationId())) {
                this.mediaChooseViewModel.Dl1(event.getId(), event.getObj());
                this.refreshAllEvent.setValue(Unit.INSTANCE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.quickalbum.alb2", "omedede", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("AlbumQuickSendLogic", "error = " + e);
        }
    }

    public final void recoveryLastSelectInfo(List<MediaModel> list) {
        if (!this.lastSelectImageList.isEmpty()) {
            int i = 0;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : this.lastSelectImageList) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(obj, getMediaFilePath((MediaModel) next))) {
                                if (next != null) {
                                    arrayList.add(next);
                                }
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.mediaChooseViewModel.ul1().setValue(arrayList);
                    Iterator<MediaModel> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.areEqual(getMediaFilePath(it2.next()), getMediaFilePath((MediaModel) CollectionsKt___CollectionsKt.last((List) arrayList)))) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    postValue(Integer.valueOf(i));
                    return;
                }
                if (ImInputDrawerExp.LIZ(Integer.valueOf(this.params.LIZ.getChatType()))) {
                    this.liveDataSelectedImage.setValue(null);
                } else {
                    getInputApi().setSelectedImage(null);
                }
                if (!this.closing) {
                    this.lastSelectImageList.clear();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0Zdf, X.0Zdf<java.lang.Integer>] */
    public AlbumQuickSendLogic(InjectionAware injectionAware) {
        InterfaceC1728130uxk toolsAlbumFastLoader;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.inputTipsApi$delegate = getInjectionAware().LJIIIZ(this, InputTipsApi.class, null);
        this.gifRecomReplyApi$delegate = getInjectionAware().LJI(this, GifRecomReplyApi.class, null);
        this.params = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.isSilent = ((Boolean) getInjectionAware().get(Boolean.class, "isSilent")).booleanValue();
        this.liveDataSelectedImage = new MutableLiveData<>();
        this.onlySeeOnceApi$delegate = getInjectionAware().LJI(this, OnlySeeOnceServiceLogic.class, null);
        this.refApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        int i = MediaChooseViewModel2.z;
        final MediaChooseViewModel2 mediaChooseViewModel2LIZ = C560550Lru.LIZ((Fragment) getInjectionAware().get(Fragment.class, null));
        this.mediaChooseViewModel = mediaChooseViewModel2LIZ;
        final Fragment fragment = (Fragment) getInjectionAware().get(Fragment.class, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1728160uxn c1728160uxn = new C1728160uxn();
        if (ImAlbumRefactorExp.LIZ()) {
            toolsAlbumFastLoader = new ToolsAlbumFastLoader(fragment, mediaChooseViewModel2LIZ);
        } else {
            toolsAlbumFastLoader = new InterfaceC1728130uxk(fragment, mediaChooseViewModel2LIZ) { // from class: X.0M6y
                public final EasyAlbumMediaLoader LIZ;

                @Override // X.InterfaceC1728130uxk
                public final void sg(Uri uri) {
                }

                @Override // X.InterfaceC1728130uxk
                public final void vg() {
                    this.LIZ.c = null;
                }

                @Override // X.InterfaceC1728130uxk
                public final void onResume() {
                    EasyAlbumMediaLoader easyAlbumMediaLoader = this.LIZ;
                    if (easyAlbumMediaLoader.f) {
                        easyAlbumMediaLoader.f = false;
                        easyAlbumMediaLoader.LIZJ();
                    }
                }

                @Override // X.InterfaceC1728130uxk
                public final void onCreate() {
                    if (((Boolean) ABFixQuickAlbumChange.LIZ.getValue()).booleanValue()) {
                        C567130M6a c567130M6a = C567130M6a.LIZ;
                        EasyAlbumMediaLoader easyAlbumMediaLoader = this.LIZ;
                        c567130M6a.getClass();
                        C567130M6a.LIZIZ(easyAlbumMediaLoader);
                    }
                }

                @Override // X.InterfaceC1728130uxk
                public final void onDestroy() {
                    if (ImFixLeakSetting.LIZ()) {
                        this.LIZ.c = null;
                    }
                    C567130M6a c567130M6a = C567130M6a.LIZ;
                    EasyAlbumMediaLoader easyAlbumMediaLoader = this.LIZ;
                    c567130M6a.getClass();
                    C567130M6a.LIZJ(easyAlbumMediaLoader);
                }

                @Override // X.InterfaceC1728130uxk
                public final void tg() {
                    if (!((Boolean) ABFixQuickAlbumChange.LIZ.getValue()).booleanValue()) {
                        C567130M6a c567130M6a = C567130M6a.LIZ;
                        EasyAlbumMediaLoader easyAlbumMediaLoader = this.LIZ;
                        c567130M6a.getClass();
                        C567130M6a.LIZJ(easyAlbumMediaLoader);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.LIZ = new EasyAlbumMediaLoader(fragment, mediaChooseViewModel2LIZ);
                }

                @Override // X.InterfaceC1728130uxk
                public final void ug(AlbumQuickSendLogic.AnonymousClass1 anonymousClass1, AlbumQuickSendLogic.AnonymousClass2 anonymousClass2, boolean z) {
                    boolean z2;
                    this.LIZ.c = anonymousClass1;
                    EasyAlbumMediaLoader easyAlbumMediaLoader = this.LIZ;
                    Integer num = 1000;
                    if (easyAlbumMediaLoader.a != null && easyAlbumMediaLoader.b != null) {
                        if (num != null) {
                            easyAlbumMediaLoader.e = num.intValue();
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!easyAlbumMediaLoader.d) {
                            MediaChooseParameters.Companion.getClass();
                            MediaChooseParameters mediaChooseParameters = MediaChooseParameters.DEFAULT;
                            MediaChooseViewModel2 mediaChooseViewModel2 = easyAlbumMediaLoader.a;
                            mediaChooseViewModel2.getClass();
                            Intrinsics.checkNotNullParameter(mediaChooseParameters, "<set-?>");
                            mediaChooseViewModel2.f = mediaChooseParameters;
                            easyAlbumMediaLoader.a.f.setSupportVideo(z);
                            easyAlbumMediaLoader.d = true;
                            MediaAlbum2 mediaAlbum2 = new MediaAlbum2(MediaAlbum2.k, MediaAlbum2.h, null, MediaAlbum2.i, 0L);
                            mediaAlbum2.g = 150;
                            if (Build.VERSION.SDK_INT >= 26) {
                                easyAlbumMediaLoader.LIZ(easyAlbumMediaLoader.b, easyAlbumMediaLoader.a, mediaAlbum2, z2);
                                if (z2) {
                                    easyAlbumMediaLoader.LIZIZ();
                                }
                            } else {
                                easyAlbumMediaLoader.LIZ(easyAlbumMediaLoader.b, easyAlbumMediaLoader.a, mediaAlbum2, false);
                            }
                        }
                    }
                    if (!((Boolean) ABFixQuickAlbumChange.LIZ.getValue()).booleanValue()) {
                        C567130M6a c567130M6a = C567130M6a.LIZ;
                        EasyAlbumMediaLoader easyAlbumMediaLoader2 = this.LIZ;
                        c567130M6a.getClass();
                        C567130M6a.LIZIZ(easyAlbumMediaLoader2);
                    }
                }
            };
        }
        c1728160uxn.LIZ = toolsAlbumFastLoader;
        this.fastAlbumDataSourceDelegate = c1728160uxn;
        this.lastSelectImageList = new ArrayList();
        this.scrollToPositionEvent = new C908420Zdd<T>() { // from class: X.0Zdf
            @Override // androidx.lifecycle.LiveData
            public final void postValue(T t2) {
                super.postValue(t2);
            }

            @Override // androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                super.setValue(t2);
            }
        };
        this.refreshAllEvent = new MutableLiveData<>();
        this.isFirstLoad = true;
        this.selectImageObserver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 320));
        this.editStartId$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(220));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMSendDirectlyEvent(C0M6J event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZLLL, getEditStartId())) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onIMSendDirectlyEvent ");
            sb.append(event.LIZ);
            sb.append(", ");
            sb.append(event.LIZIZ);
            sb.append(", ");
            sb.append(event.LIZJ);
            IMLog.i("AlbumQuickSendLogic", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(event.LIZ, this.params.LIZ.getConversationId()) && !event.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.params.LIZ.getConversationId());
                sb2.append("_edit");
                C1744080vNT.LJIIIZ(event, StringBuilderCache.release(sb2), LinkScene.UPLOAD);
                ImEditOutData imEditOutData = event.LIZIZ;
                updateModelThenRefresh(imEditOutData);
                List<MediaModel> value = this.mediaChooseViewModel.ul1().getValue();
                if (value != null && value.size() == 1) {
                    C1744080vNT.LJI(event, value.get(0), LinkScene.UPLOAD);
                    C525180Kbx.LIZ.getClass();
                    C525180Kbx.LIZ(1, "quick");
                    String conversationId = this.params.LIZ.getConversationId();
                    boolean zIsSendRaw = isSendRaw();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1724530urw.LIZ(this.params.LIZ, linkedHashMap);
                    C525180Kbx.LIZIZ(conversationId, value, zIsSendRaw, new ImageUploadLogParams("message_top_bar", "message_top_bar", null, null, null, linkedHashMap), false, null, null, null, null, 384);
                    if (imEditOutData != null) {
                        C0M7I.LJI((Activity) getInjectionAware().get(Activity.class, null), value);
                        this.mediaChooseViewModel.v.clear();
                    }
                }
                resetAfterSend();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.quickalbum.alb2", "oimsendir3e", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onIMSendDirectlyEvent error = ");
            sb3.append(e);
            IMLog.i("AlbumQuickSendLogic", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void sendImage(Context context, boolean z, boolean z2) {
        boolean z3;
        C1717500ugb value;
        String str;
        C1717500ugb value2;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1866920yZb.LIZ(context)) {
            return;
        }
        List<MediaModel> value3 = this.liveDataSelectedImage.getValue();
        OnlySeeOnceServiceLogic onlySeeOnceApi = getOnlySeeOnceApi();
        if (onlySeeOnceApi != null && onlySeeOnceApi.LJIILLIIL()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (value3 != null && !value3.isEmpty()) {
            if (!getRefApi().hasRefMsg() && !getQuickReplyApi().hasContent()) {
                sendSelectedImage(z3, z, null);
                return;
            }
            if (getRefApi().generateRefMsgInfo(new int[0]) != null) {
                C1717080ufv c1717080ufv = MsgRefInfoWrapper.Companion;
                ReferenceInfo referenceInfoGenerateRefMsgInfo = getRefApi().generateRefMsgInfo(new int[0]);
                c1717080ufv.getClass();
                sendSelectedImage(z3, z, C1717080ufv.LIZJ(referenceInfoGenerateRefMsgInfo));
                LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
                if (exposureState != null && (value2 = exposureState.getValue()) != null && (str2 = value2.LIZ) != null && str2.length() != 0) {
                    return;
                }
                getRefApi().onMsgSend();
                getRefApi().clear(false);
                return;
            }
            C1717080ufv c1717080ufv2 = MsgRefInfoWrapper.Companion;
            ExternalRefInfo externalRefInfoGenerateExternalRefInfo = getQuickReplyApi().generateExternalRefInfo();
            c1717080ufv2.getClass();
            sendSelectedImage(z3, z, C1717080ufv.LIZLLL(externalRefInfoGenerateExternalRefInfo));
            LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
            if (exposureState2 != null && (value = exposureState2.getValue()) != null && (str = value.LIZ) != null && str.length() != 0) {
                return;
            }
            getQuickReplyApi().clear(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi
    public void sendSelectedImage(boolean z, boolean z2, MsgRefInfoWrapper msgRefInfoWrapper) {
        mediaSendMob();
        this.lastSelectImageList.clear();
        List<MediaModel> value = this.mediaChooseViewModel.ul1().getValue();
        if (value == null) {
            return;
        }
        List listLIZ = C0M7P.LIZ(value);
        resetAfterSend();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            HashMap map = new HashMap();
            map.put("content_source", "upload");
            Iterator it = listLIZ.iterator();
            while (it.hasNext()) {
                C1744080vNT.LIZ(it.next(), this.params.LIZ.getConversationId(), LinkScene.UPLOAD);
            }
            String str = null;
            if (z2) {
                C525180Kbx c525180Kbx = C525180Kbx.LIZ;
                int size = listLIZ.size();
                c525180Kbx.getClass();
                C525180Kbx.LIZ(size, "quick_pic_switch");
                String str2 = C1745440vPf.LIZ;
                C1745440vPf.LIZIZ(this.params.LIZ.getConversationId(), listLIZ, new ImageUploadLogParams("message_top_bar", "message_top_bar", null, CommonExtKt.LJII(null, ConversationExtKt.LLIFFJFJJ(this.params.LIZ.getConversationId())), map, msgResponseParams()), this.params.LIZ.isGroupChat(), null);
            } else {
                C525180Kbx c525180Kbx2 = C525180Kbx.LIZ;
                int size2 = listLIZ.size();
                c525180Kbx2.getClass();
                C525180Kbx.LIZ(size2, "quick");
                str = null;
                C525180Kbx.LIZIZ(this.params.LIZ.getConversationId(), listLIZ, this.mediaChooseViewModel.h, new ImageUploadLogParams("message_top_bar", "message_top_bar", null, null, map, msgResponseParams()), z, msgRefInfoWrapper, null, null, null, 384);
            }
            C0M7I.LJI((Activity) getInjectionAware().get(Activity.class, str), listLIZ);
            this.mediaChooseViewModel.v.clear();
            setSendRaw(false);
        }
    }

    public static /* synthetic */ void onMultiPanelClose$default(AlbumQuickSendLogic albumQuickSendLogic, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        albumQuickSendLogic.onMultiPanelClose(z);
    }
}
