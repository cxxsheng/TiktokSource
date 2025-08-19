package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09OD;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C21248617yr;
import X.C21249117yw;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CarnivalTouchMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ICarnivalTouchMessage>, ICarnivalTouchMessage {
    public static final C09OD Companion = new C09OD();
    public static final InterfaceC21248117ym<CarnivalTouchMessage> META;
    public static final InterfaceC21252217zR meta_combo_tray_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_position;
    public static final InterfaceC21252217zR meta_gift_panel_topbar;
    public static final InterfaceC21252217zR meta_now_millis;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_to_user;

    @SerializedName("combo_tray_info")
    public IComboTrayInfo _comboTrayInfo;

    @SerializedName("to_user")
    public IBaseUser _currentAnchor;

    @SerializedName("display_position")
    public int _displayPosition;

    @SerializedName("gift_panel_topbar")
    public IGiftPanelTopBar _giftPanelTopBar;

    @SerializedName(Scene.SCENE_SERVICE)
    public String _scene;

    @SerializedName("now_millis")
    public long _timeStamp;
    public final transient FlexModelDelegate<ICarnivalTouchMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public IComboTrayInfo getComboTrayInfo() {
        return this._comboTrayInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public IBaseUser getCurrentAnchor() {
        return this._currentAnchor;
    }

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public int getDisplayPosition() {
        return this._displayPosition;
    }

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public IGiftPanelTopBar getGiftPanelTopBar() {
        return this._giftPanelTopBar;
    }

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public String getScene() {
        return this._scene;
    }

    @Override // com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage
    public long getTimeStamp() {
        return this._timeStamp;
    }

    public final IComboTrayInfo get_comboTrayInfo() {
        return this._comboTrayInfo;
    }

    public final IBaseUser get_currentAnchor() {
        return this._currentAnchor;
    }

    public final int get_displayPosition() {
        return this._displayPosition;
    }

    public final IGiftPanelTopBar get_giftPanelTopBar() {
        return this._giftPanelTopBar;
    }

    public final String get_scene() {
        return this._scene;
    }

    public final long get_timeStamp() {
        return this._timeStamp;
    }

    public void setCurrentAnchor(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<set-?>");
        this._currentAnchor = iBaseUser;
    }

    public final void set_comboTrayInfo(IComboTrayInfo value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._comboTrayInfo = value;
    }

    public final void set_currentAnchor(IBaseUser value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._currentAnchor = value;
    }

    public final void set_displayPosition(int i) {
        this._displayPosition = i;
    }

    public final void set_giftPanelTopBar(IGiftPanelTopBar value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._giftPanelTopBar = value;
    }

    public final void set_scene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._scene = value;
    }

    public final void set_timeStamp(long j) {
        this._timeStamp = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ICarnivalTouchMessage> getDelegate() {
        return this.delegate;
    }

    public CarnivalTouchMessage() {
        this.type = MessageType.CARNIVAL_TOUCH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ICarnivalTouchMessage.class, this);
        this._scene = "";
        this._currentAnchor = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        this._giftPanelTopBar = (IGiftPanelTopBar) C21249117yw.LIZ(IGiftPanelTopBar.class);
        this._comboTrayInfo = (IComboTrayInfo) C21249117yw.LIZ(IComboTrayInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, C260390A2g.LIZJ, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user", 7, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1363));
        meta_to_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("now_millis", 5, C0A2Z.LIZJ, null);
        meta_now_millis = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gift_panel_topbar", 3, new C21247617yh("webcast.im.GiftPanelTopBar"), AFLambdaS301S0000000_5.get$arr$(1362));
        meta_gift_panel_topbar = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("combo_tray_info", 4, new C21247617yh("webcast.im.ComboTrayInfo"), AFLambdaS301S0000000_5.get$arr$(1360));
        meta_combo_tray_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("display_position", 6, C260330A2a.LIZJ, null);
        meta_display_position = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1361));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CarnivalTouchMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftTouchMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(CarnivalTouchMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ICarnivalTouchMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ICarnivalTouchMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarnivalTouchMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.CARNIVAL_TOUCH_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ICarnivalTouchMessage.class, this);
        this._scene = "";
        this._currentAnchor = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        this._giftPanelTopBar = (IGiftPanelTopBar) C21249117yw.LIZ(IGiftPanelTopBar.class);
        this._comboTrayInfo = (IComboTrayInfo) C21249117yw.LIZ(IComboTrayInfo.class);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
