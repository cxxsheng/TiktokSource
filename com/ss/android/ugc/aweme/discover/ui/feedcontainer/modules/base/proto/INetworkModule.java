package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto;

import X.C0ZHN;
import X.C0ZJ2;
import X.C0ZJ6;
import X.C1183850gns;
import X.C1196770h8i;
import X.InterfaceC901430ZHu;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes15.dex */
public interface INetworkModule<MODEL> extends C0ZHN, InterfaceC901430ZHu {
    C1196770h8i<C0ZJ6<MODEL>> U6();

    void cancelRequest();

    C1196770h8i<C0ZJ2> q6();

    C1183850gns<?> rK();

    MODEL wv();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadState[] $VALUES;
        public static final LoadState EMPTY;
        public static final LoadState ERROR;
        public static final LoadState FINISH;
        public static final LoadState LOADMORE_FINISH;
        public static final LoadState NETWORK_THEN;
        public static final LoadState REFRESH_FINISH;
        public static final LoadState START;
        public static final LoadState SUCCESS;

        public static EnumEntries<LoadState> getEntries() {
            return $ENTRIES;
        }

        public static LoadState[] values() {
            return (LoadState[]) $VALUES.clone();
        }

        static {
            LoadState loadState = new LoadState("START", 0);
            START = loadState;
            LoadState loadState2 = new LoadState("NETWORK_THEN", 1);
            NETWORK_THEN = loadState2;
            LoadState loadState3 = new LoadState("FINISH", 2);
            FINISH = loadState3;
            LoadState loadState4 = new LoadState("REFRESH_FINISH", 3);
            REFRESH_FINISH = loadState4;
            LoadState loadState5 = new LoadState("LOADMORE_FINISH", 4);
            LOADMORE_FINISH = loadState5;
            LoadState loadState6 = new LoadState("SUCCESS", 5);
            SUCCESS = loadState6;
            LoadState loadState7 = new LoadState("ERROR", 6);
            ERROR = loadState7;
            LoadState loadState8 = new LoadState("EMPTY", 7);
            EMPTY = loadState8;
            LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4, loadState5, loadState6, loadState7, loadState8};
            $VALUES = loadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
        }

        public static LoadState valueOf(String str) {
            return (LoadState) Enum.valueOf(LoadState.class, str);
        }

        public LoadState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RequestSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestSource[] $VALUES;
        public static final RequestSource CORRECT;
        public static final RequestSource DEFAULT;

        public static EnumEntries<RequestSource> getEntries() {
            return $ENTRIES;
        }

        public static RequestSource[] values() {
            return (RequestSource[]) $VALUES.clone();
        }

        static {
            RequestSource requestSource = new RequestSource("DEFAULT", 0);
            DEFAULT = requestSource;
            RequestSource requestSource2 = new RequestSource("CORRECT", 1);
            CORRECT = requestSource2;
            RequestSource[] requestSourceArr = {requestSource, requestSource2};
            $VALUES = requestSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestSourceArr);
        }

        public static RequestSource valueOf(String str) {
            return (RequestSource) Enum.valueOf(RequestSource.class, str);
        }

        public RequestSource(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType LOAD_MORE;
        public static final RequestType REFRESH;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static {
            RequestType requestType = new RequestType("REFRESH", 0);
            REFRESH = requestType;
            RequestType requestType2 = new RequestType("LOAD_MORE", 1);
            LOAD_MORE = requestType2;
            RequestType[] requestTypeArr = {requestType, requestType2};
            $VALUES = requestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public RequestType(String str, int i) {
        }
    }
}
