package com.bytedance.ug.sdk.poi.model;

/* loaded from: classes38.dex */
public enum PoiOperationType {
    ENTER_POST_PAGE(1001),
    POST(1002),
    SAVE_DRAFT(1003),
    GIVE_UP_POST(1004),
    TURN_PAGE(1005),
    SELECT_POI_FROM_LIST(1006),
    SELECT_POI_FROM_RECOMMEND(1007),
    DELETE_POI(1008),
    SLIDE_RECOMMEND(1009),
    OPEN_POI_LIST(1010),
    CLOSE_POI_LIST(1011),
    SEARCH_KEY_WORD(1012),
    EMPTY_SEARCH(1013);

    public int operationCode;

    public int getOperationCode() {
        return this.operationCode;
    }

    public static PoiOperationType valueOf(int i) {
        for (PoiOperationType poiOperationType : values()) {
            if (poiOperationType.getOperationCode() == i) {
                return poiOperationType;
            }
        }
        return null;
    }

    PoiOperationType(int i) {
        this.operationCode = i;
    }
}
