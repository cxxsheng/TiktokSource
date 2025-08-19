package com.bytedance.ttcjpaysdk.code.common.api;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes35.dex */
public interface IByteSyncAbility extends IHostAbility {

    public interface WsConnectStateListener {
        void onReceiveConnectEvent(WsConnectState wsConnectState);
    }

    void connectWs(String str);

    void initByteSync(Context context);

    boolean isConnected();

    Object registerWsConnectStateListener(WsConnectStateListener wsConnectStateListener);

    void unRegisterWsConnectStateListener(Object obj);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WsConnectState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WsConnectState[] $VALUES;
        public static final WsConnectState CONNECTED;
        public static final WsConnectState CONNECTING;
        public static final WsConnectState CONNECTION_UNKNOWN;
        public static final WsConnectState CONNECT_CLOSED;
        public static final WsConnectState CONNECT_FAILED;
        public final String state;

        public static EnumEntries<WsConnectState> getEntries() {
            return $ENTRIES;
        }

        public final String getState() {
            return this.state;
        }

        public static WsConnectState[] values() {
            return (WsConnectState[]) $VALUES.clone();
        }

        static {
            WsConnectState wsConnectState = new WsConnectState("CONNECTING", 0, "connecting");
            CONNECTING = wsConnectState;
            WsConnectState wsConnectState2 = new WsConnectState("CONNECT_FAILED", 1, "failed");
            CONNECT_FAILED = wsConnectState2;
            WsConnectState wsConnectState3 = new WsConnectState("CONNECT_CLOSED", 2, "closed");
            CONNECT_CLOSED = wsConnectState3;
            WsConnectState wsConnectState4 = new WsConnectState("CONNECTED", 3, "connected");
            CONNECTED = wsConnectState4;
            WsConnectState wsConnectState5 = new WsConnectState("CONNECTION_UNKNOWN", 4, "unknown");
            CONNECTION_UNKNOWN = wsConnectState5;
            WsConnectState[] wsConnectStateArr = {wsConnectState, wsConnectState2, wsConnectState3, wsConnectState4, wsConnectState5};
            $VALUES = wsConnectStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wsConnectStateArr);
        }

        public static WsConnectState valueOf(String str) {
            return (WsConnectState) Enum.valueOf(WsConnectState.class, str);
        }

        public WsConnectState(String str, int i, String str2) {
            this.state = str2;
        }
    }
}
