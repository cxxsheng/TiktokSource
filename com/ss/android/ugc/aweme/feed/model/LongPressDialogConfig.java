package com.ss.android.ugc.aweme.feed.model;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressDialogConfig {
    public final String actionPage;
    public final Integer actionSource;
    public LongPressDialogAnchorConfig anchorConfig;
    public final Aweme aweme;
    public final Integer dialogStyle;
    public final float dimAmount;
    public final boolean disableAllHeader;
    public final MutableLiveData<Boolean> dismissEvent;
    public final LiveData<Boolean> downLoadingChangeEvent;
    public final String enterFrom;
    public final String enterMethod;
    public final int extraBottomPadding;
    public final Map<String, Object> extraMobParams;
    public final Bundle extras;
    public final boolean filterGroupChat;
    public final boolean filterIMShare;
    public final Boolean imNeedExternalHandle;
    public final Boolean isIMEnabled;
    public Map<String, String> liveGlobalParams;
    public WeakReference<ILivePlayerClient> livePlayerClient;
    public LongPressDialogMobBean mobBean;
    public final Boolean needMoreFriendCell;
    public final boolean needMoreFriendCellWhenEmpty;
    public final Boolean needOptionItem;
    public final Boolean needPublishPrivateCell;
    public final Boolean needSaveDraftCell;
    public final Boolean needSaveLocalCell;
    public final Boolean needShieldPublishPrivateCell;
    public final Boolean needShowDownloadStatus;
    public final Function2<LongPressPanelClickEvent, Bundle, Unit> onEventCallback;
    public final Function3<Room, String, String, Unit> onLiveReportClickListener;
    public final String previousPage;
    public final String scene;
    public final String shareBtnText;
    public final String tabName;

    public static final class Builder {
        public String actionPage;
        public Integer actionSource;
        public LongPressDialogAnchorConfig anchorConfig;
        public Aweme aweme;
        public Integer dialogStyle;
        public float dimAmount;
        public boolean disableAllHeader;
        public MutableLiveData<Boolean> dismissEvent;
        public LiveData<Boolean> downLoadingChangeEvent;
        public String enterFrom;
        public String enterMethod;
        public Map<String, ? extends Object> extraMobParams;
        public Bundle extras;
        public boolean filterGroupChat;
        public boolean filterIMShare;
        public Boolean imNeedExternalHandle;
        public Boolean isIMEnabled;
        public Map<String, String> liveGlobalParams;
        public WeakReference<ILivePlayerClient> livePlayerClient;
        public Boolean needMoreFriendCell;
        public boolean needMoreFriendCellWhenEmpty;
        public Boolean needOptionItem;
        public Boolean needPublishPrivateCell;
        public Boolean needSaveDraftCell;
        public Boolean needSaveLocalCell;
        public boolean needShowDownloadStatus;
        public Function3<? super Room, ? super String, ? super String, Unit> onLiveReportClickListener;
        public String panelType;
        public String previousPage;
        public String scene;
        public String shareBtnText;
        public String tabName;
        public Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> onEventCallback = AFLambdaS437S0000000_24.get$arr$(10);
        public int extraBottomPadding = -1;
        public Boolean needShieldPublishPrivateCell = Boolean.FALSE;
        public LongPressDialogMobBean mobBean = new LongPressDialogMobBean(0);

        public final void LJFF() {
            this.disableAllHeader = true;
        }

        public final void LJJJLZIJ() {
            this.needMoreFriendCellWhenEmpty = true;
        }

        public final String LJIILJJIL() {
            return this.actionPage;
        }

        public final Integer LJIILL() {
            return this.actionSource;
        }

        public final LongPressDialogAnchorConfig LJIILLIIL() {
            return this.anchorConfig;
        }

        public final Aweme LJIIZILJ() {
            return this.aweme;
        }

        public final Integer LJIJ() {
            return this.dialogStyle;
        }

        public final float LJIJI() {
            return this.dimAmount;
        }

        public final boolean LJIJJ() {
            return this.disableAllHeader;
        }

        public final MutableLiveData<Boolean> LJIJJLI() {
            return this.dismissEvent;
        }

        public final LiveData<Boolean> LJIL() {
            return this.downLoadingChangeEvent;
        }

        public final String LJJ() {
            return this.enterFrom;
        }

        public final String LJJI() {
            return this.enterMethod;
        }

        public final int LJJIFFI() {
            return this.extraBottomPadding;
        }

        public final Map<String, Object> LJJII() {
            return this.extraMobParams;
        }

        public final Bundle LJJIII() {
            return this.extras;
        }

        public final boolean LJJIIJ() {
            return this.filterGroupChat;
        }

        public final boolean LJJIIJZLJL() {
            return this.filterIMShare;
        }

        public final Boolean LJJIIZ() {
            return this.imNeedExternalHandle;
        }

        public final Map<String, String> LJJIIZI() {
            return this.liveGlobalParams;
        }

        public final WeakReference<ILivePlayerClient> LJJIJ() {
            return this.livePlayerClient;
        }

        public final LongPressDialogMobBean LJJIJIIJI() {
            return this.mobBean;
        }

        public final Boolean LJJIJIIJIL() {
            return this.needMoreFriendCell;
        }

        public final boolean LJJIJIL() {
            return this.needMoreFriendCellWhenEmpty;
        }

        public final Boolean LJJIJL() {
            return this.needOptionItem;
        }

        public final Boolean LJJIJLIJ() {
            return this.needPublishPrivateCell;
        }

        public final Boolean LJJIL() {
            return this.needSaveDraftCell;
        }

        public final Boolean LJJIZ() {
            return this.needSaveLocalCell;
        }

        public final Boolean LJJJ() {
            return this.needShieldPublishPrivateCell;
        }

        public final boolean LJJJI() {
            return this.needShowDownloadStatus;
        }

        public final Function2<LongPressPanelClickEvent, Bundle, Unit> LJJJIL() {
            return this.onEventCallback;
        }

        public final Function3<Room, String, String, Unit> LJJJJ() {
            return this.onLiveReportClickListener;
        }

        public final String LJJJJI() {
            return this.previousPage;
        }

        public final String LJJJJIZL() {
            return this.scene;
        }

        public final String LJJJJJ() {
            return this.shareBtnText;
        }

        public final String LJJJJJL() {
            return this.tabName;
        }

        public final Boolean LJJJJLI() {
            return this.isIMEnabled;
        }

        public final void LJ() {
            this.dimAmount = 0.5f;
        }

        public final void LJJJJL() {
            this.imNeedExternalHandle = Boolean.TRUE;
        }

        public final void LJJJJLL() {
            this.isIMEnabled = Boolean.TRUE;
        }

        public final void LJJJLL() {
            this.needMoreFriendCell = Boolean.TRUE;
        }

        public final void LJJJZ() {
            this.needOptionItem = Boolean.FALSE;
        }

        public final void LJJLIIIJLLLLLLLZ() {
            this.shareBtnText = "发送";
        }

        public final void LIZ(String str) {
            this.actionPage = str;
        }

        public final void LIZIZ(LongPressDialogAnchorConfig longPressDialogAnchorConfig) {
            this.anchorConfig = longPressDialogAnchorConfig;
        }

        public final void LIZJ(Aweme aweme) {
            this.aweme = aweme;
        }

        public final void LJI(MutableLiveData mutableLiveData) {
            this.dismissEvent = mutableLiveData;
        }

        public final void LJII(String str) {
            this.enterFrom = str;
        }

        public final void LJIIIIZZ(String str) {
            this.enterMethod = str;
        }

        public final void LJIIIZ(int i) {
            this.extraBottomPadding = i;
        }

        public final void LJIIL(boolean z) {
            this.filterGroupChat = z;
        }

        public final void LJIILIIL(boolean z) {
            this.filterIMShare = z;
        }

        public final void LJJJJZ(Map map) {
            this.liveGlobalParams = map;
        }

        public final void LJJJJZI(WeakReference weakReference) {
            this.livePlayerClient = weakReference;
        }

        public final void LJJL(Boolean bool) {
            this.needPublishPrivateCell = bool;
        }

        public final void LJJLIIIJ(boolean z) {
            this.needShowDownloadStatus = z;
        }

        public final void LJJLIIIJJIZ(String str) {
            this.panelType = str;
        }

        public final void LJJLIIIJL(String str) {
            this.previousPage = str;
        }

        public final void LJJLIIIJLJLI(String str) {
            this.scene = str;
        }

        public final void LJJLIIJ(String str) {
            this.tabName = str;
        }

        public final void LJJLIL(LiveData liveData) {
            this.downLoadingChangeEvent = liveData;
        }

        public final Builder needShieldPublishPrivateCell(Boolean bool) {
            this.needShieldPublishPrivateCell = bool;
            return this;
        }

        public final void setExtras(Bundle bundle) {
            this.extras = bundle;
        }

        public final void LIZLLL(int i) {
            this.dialogStyle = Integer.valueOf(i);
        }

        public final void LJIIJ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.extras = bundle;
        }

        public final void LJIIJJI(Map map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.extraMobParams = map;
        }

        public final void LJJJLIIL(LongPressDialogMobBean bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            this.mobBean = bean;
        }

        public final void LJJLI(boolean z) {
            this.needSaveDraftCell = Boolean.valueOf(z);
        }

        public final void LJJLIIIIJ(boolean z) {
            this.needSaveLocalCell = Boolean.valueOf(z);
        }

        public final void LJJLIIIJILLIZJL(Function2 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.onEventCallback = callback;
        }

        public final void LJJLIIIJJI(Function3 listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onLiveReportClickListener = listener;
        }
    }

    public final String LIZ() {
        return this.actionPage;
    }

    public final Integer LIZIZ() {
        return this.actionSource;
    }

    public final LongPressDialogAnchorConfig LIZJ() {
        return this.anchorConfig;
    }

    public final Aweme LIZLLL() {
        return this.aweme;
    }

    public final Integer LJ() {
        return this.dialogStyle;
    }

    public final float LJFF() {
        return this.dimAmount;
    }

    public final boolean LJI() {
        return this.disableAllHeader;
    }

    public final MutableLiveData<Boolean> LJII() {
        return this.dismissEvent;
    }

    public final LiveData<Boolean> LJIIIIZZ() {
        return this.downLoadingChangeEvent;
    }

    public final String LJIIIZ() {
        return this.enterFrom;
    }

    public final String LJIIJ() {
        return this.enterMethod;
    }

    public final int LJIIJJI() {
        return this.extraBottomPadding;
    }

    public final Map<String, Object> LJIIL() {
        return this.extraMobParams;
    }

    public final Bundle LJIILIIL() {
        return this.extras;
    }

    public final boolean LJIILJJIL() {
        return this.filterGroupChat;
    }

    public final boolean LJIILL() {
        return this.filterIMShare;
    }

    public final Boolean LJIILLIIL() {
        return this.imNeedExternalHandle;
    }

    public final Map<String, String> LJIIZILJ() {
        return this.liveGlobalParams;
    }

    public final WeakReference<ILivePlayerClient> LJIJ() {
        return this.livePlayerClient;
    }

    public final LongPressDialogMobBean LJIJI() {
        return this.mobBean;
    }

    public final Boolean LJIJJ() {
        return this.needMoreFriendCell;
    }

    public final boolean LJIJJLI() {
        return this.needMoreFriendCellWhenEmpty;
    }

    public final Boolean LJIL() {
        return this.needOptionItem;
    }

    public final Boolean LJJ() {
        return this.needPublishPrivateCell;
    }

    public final Boolean LJJI() {
        return this.needSaveDraftCell;
    }

    public final Boolean LJJIFFI() {
        return this.needSaveLocalCell;
    }

    public final Boolean LJJII() {
        return this.needShieldPublishPrivateCell;
    }

    public final Boolean LJJIII() {
        return this.needShowDownloadStatus;
    }

    public final Function2<LongPressPanelClickEvent, Bundle, Unit> LJJIIJ() {
        return this.onEventCallback;
    }

    public final Function3<Room, String, String, Unit> LJJIIJZLJL() {
        return this.onLiveReportClickListener;
    }

    public final String LJJIIZ() {
        return this.previousPage;
    }

    public final String LJJIIZI() {
        return this.scene;
    }

    public final String LJJIJ() {
        return this.shareBtnText;
    }

    public final String LJJIJIIJI() {
        return this.tabName;
    }

    public final Boolean LJJIJIIJIL() {
        return this.isIMEnabled;
    }

    public LongPressDialogConfig(Builder builder) {
        this.mobBean = new LongPressDialogMobBean(0);
        this.aweme = builder.LJIIZILJ();
        this.enterFrom = builder.LJJ();
        this.previousPage = builder.LJJJJI();
        this.enterMethod = builder.LJJI();
        this.scene = builder.LJJJJIZL();
        this.onLiveReportClickListener = builder.LJJJJ();
        this.actionSource = builder.LJIILL();
        this.actionPage = builder.LJIILJJIL();
        this.dialogStyle = builder.LJIJ();
        this.tabName = builder.LJJJJJL();
        this.mobBean = builder.LJJIJIIJI();
        this.needOptionItem = builder.LJJIJL();
        this.needMoreFriendCell = builder.LJJIJIIJIL();
        this.needMoreFriendCellWhenEmpty = builder.LJJIJIL();
        this.needSaveLocalCell = builder.LJJIZ();
        this.needPublishPrivateCell = builder.LJJIJLIJ();
        this.needSaveDraftCell = builder.LJJIL();
        this.isIMEnabled = builder.LJJJJLI();
        this.imNeedExternalHandle = builder.LJJIIZ();
        this.onEventCallback = builder.LJJJIL();
        this.extraBottomPadding = builder.LJJIFFI();
        this.dimAmount = builder.LJIJI();
        this.extras = builder.LJJIII();
        this.extraMobParams = builder.LJJII();
        this.filterGroupChat = builder.LJJIIJ();
        this.filterIMShare = builder.LJJIIJZLJL();
        this.dismissEvent = builder.LJIJJLI();
        this.needShowDownloadStatus = Boolean.valueOf(builder.LJJJI());
        this.downLoadingChangeEvent = builder.LJIL();
        this.needShieldPublishPrivateCell = builder.LJJJ();
        this.livePlayerClient = builder.LJJIJ();
        this.liveGlobalParams = builder.LJJIIZI();
        this.shareBtnText = builder.LJJJJJ();
        this.disableAllHeader = builder.LJIJJ();
        this.anchorConfig = builder.LJIILLIIL();
    }
}
