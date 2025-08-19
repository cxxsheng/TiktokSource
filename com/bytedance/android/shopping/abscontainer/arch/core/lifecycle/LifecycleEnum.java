package com.bytedance.android.shopping.abscontainer.arch.core.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LifecycleEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifecycleEnum[] $VALUES;
    public static final LifecycleEnum FLOW_FIRST_SCREEN_RENDER_FINISHED;
    public static final LifecycleEnum FLOW_PROTOCOL_DISPATCH_END;
    public static final LifecycleEnum FLOW_PROTOCOL_RELOAD_END;
    public static final LifecycleEnum FLOW_QUERY_FETCH_FAILED;
    public static final LifecycleEnum FLOW_QUERY_FETCH_SUCCEED;
    public static final LifecycleEnum FLOW_UPLINK_FAILED;
    public static final LifecycleEnum FLOW_UPLINK_START;
    public static final LifecycleEnum FLOW_UPLINK_SUCCEED;
    public static final LifecycleEnum INTERCEPT_CLOSE_PAGE;
    public static final LifecycleEnum INTERCEPT_PROCESSOR;
    public static final LifecycleEnum INTERCEPT_TRACKER;
    public static final LifecycleEnum INTERCEPT_UPLINK;
    public static final LifecycleEnum INTERCEPT_YATA_TRIGGER;
    public static final LifecycleEnum ON_BODY_CONTAINER_SCROLLED;
    public static final LifecycleEnum ON_CATCH_ERROR;
    public static final LifecycleEnum ON_PAGE_LOADING;
    public static final LifecycleEnum ON_POPUP_CONTAINER_SCROLLED;
    public static final LifecycleEnum ON_POPUP_DISMISS;
    public static final LifecycleEnum ON_POPUP_MASK_CLICK;
    public static final LifecycleEnum ON_POPUP_SHOW;
    public static final LifecycleEnum ON_POPUP_WILL_SHOW;
    public static final LifecycleEnum PAGE_DID_APPEAR;
    public static final LifecycleEnum PAGE_DID_MOUNT;
    public static final LifecycleEnum PAGE_WILL_DISAPPEAR;
    public static final LifecycleEnum PAGE_WILL_UNMOUNT;
    public final String value;

    public static EnumEntries<LifecycleEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LifecycleEnum[] values() {
        return (LifecycleEnum[]) $VALUES.clone();
    }

    static {
        LifecycleEnum lifecycleEnum = new LifecycleEnum("ON_CATCH_ERROR", 0, "onCatchError");
        ON_CATCH_ERROR = lifecycleEnum;
        LifecycleEnum lifecycleEnum2 = new LifecycleEnum("PAGE_DID_MOUNT", 1, "pageDidMount");
        PAGE_DID_MOUNT = lifecycleEnum2;
        LifecycleEnum lifecycleEnum3 = new LifecycleEnum("PAGE_WILL_UNMOUNT", 2, "pageWillUnmount");
        PAGE_WILL_UNMOUNT = lifecycleEnum3;
        LifecycleEnum lifecycleEnum4 = new LifecycleEnum("PAGE_DID_APPEAR", 3, "pageDidAppear");
        PAGE_DID_APPEAR = lifecycleEnum4;
        LifecycleEnum lifecycleEnum5 = new LifecycleEnum("PAGE_WILL_DISAPPEAR", 4, "pageWillDisappear");
        PAGE_WILL_DISAPPEAR = lifecycleEnum5;
        LifecycleEnum lifecycleEnum6 = new LifecycleEnum("FLOW_QUERY_FETCH_SUCCEED", 5, "flowQueryFetchSucceed");
        FLOW_QUERY_FETCH_SUCCEED = lifecycleEnum6;
        LifecycleEnum lifecycleEnum7 = new LifecycleEnum("FLOW_QUERY_FETCH_FAILED", 6, "flowQueryFetchFailed");
        FLOW_QUERY_FETCH_FAILED = lifecycleEnum7;
        LifecycleEnum lifecycleEnum8 = new LifecycleEnum("FLOW_FIRST_SCREEN_RENDER_FINISHED", 7, "flowFirstScreenRenderFinished");
        FLOW_FIRST_SCREEN_RENDER_FINISHED = lifecycleEnum8;
        LifecycleEnum lifecycleEnum9 = new LifecycleEnum("FLOW_UPLINK_START", 8, "flowUplinkStart");
        FLOW_UPLINK_START = lifecycleEnum9;
        LifecycleEnum lifecycleEnum10 = new LifecycleEnum("FLOW_UPLINK_SUCCEED", 9, "flowUplinkSucceed");
        FLOW_UPLINK_SUCCEED = lifecycleEnum10;
        LifecycleEnum lifecycleEnum11 = new LifecycleEnum("FLOW_UPLINK_FAILED", 10, "flowUplinkFailed");
        FLOW_UPLINK_FAILED = lifecycleEnum11;
        LifecycleEnum lifecycleEnum12 = new LifecycleEnum("FLOW_PROTOCOL_DISPATCH_END", 11, "flowProtocolDispatchEnd");
        FLOW_PROTOCOL_DISPATCH_END = lifecycleEnum12;
        LifecycleEnum lifecycleEnum13 = new LifecycleEnum("FLOW_PROTOCOL_RELOAD_END", 12, "flowProtocolReloadEnd");
        FLOW_PROTOCOL_RELOAD_END = lifecycleEnum13;
        LifecycleEnum lifecycleEnum14 = new LifecycleEnum("INTERCEPT_UPLINK", 13, "interceptUplink");
        INTERCEPT_UPLINK = lifecycleEnum14;
        LifecycleEnum lifecycleEnum15 = new LifecycleEnum("INTERCEPT_TRACKER", 14, "interceptTracker");
        INTERCEPT_TRACKER = lifecycleEnum15;
        LifecycleEnum lifecycleEnum16 = new LifecycleEnum("INTERCEPT_YATA_TRIGGER", 15, "interceptYataTrigger");
        INTERCEPT_YATA_TRIGGER = lifecycleEnum16;
        LifecycleEnum lifecycleEnum17 = new LifecycleEnum("INTERCEPT_PROCESSOR", 16, "interceptProcessor");
        INTERCEPT_PROCESSOR = lifecycleEnum17;
        LifecycleEnum lifecycleEnum18 = new LifecycleEnum("INTERCEPT_CLOSE_PAGE", 17, "interceptClosePage");
        INTERCEPT_CLOSE_PAGE = lifecycleEnum18;
        LifecycleEnum lifecycleEnum19 = new LifecycleEnum("ON_POPUP_CONTAINER_SCROLLED", 18, "onPopupContainerScrolled");
        ON_POPUP_CONTAINER_SCROLLED = lifecycleEnum19;
        LifecycleEnum lifecycleEnum20 = new LifecycleEnum("ON_BODY_CONTAINER_SCROLLED", 19, "onBodyContainerScrolled");
        ON_BODY_CONTAINER_SCROLLED = lifecycleEnum20;
        LifecycleEnum lifecycleEnum21 = new LifecycleEnum("ON_PAGE_LOADING", 20, "onPageLoading");
        ON_PAGE_LOADING = lifecycleEnum21;
        LifecycleEnum lifecycleEnum22 = new LifecycleEnum("ON_POPUP_SHOW", 21, "onPopupShow");
        ON_POPUP_SHOW = lifecycleEnum22;
        LifecycleEnum lifecycleEnum23 = new LifecycleEnum("ON_POPUP_DISMISS", 22, "onPopupDismiss");
        ON_POPUP_DISMISS = lifecycleEnum23;
        LifecycleEnum lifecycleEnum24 = new LifecycleEnum("ON_POPUP_WILL_SHOW", 23, "onPopupWillShow");
        ON_POPUP_WILL_SHOW = lifecycleEnum24;
        LifecycleEnum lifecycleEnum25 = new LifecycleEnum("ON_POPUP_MASK_CLICK", 24, "onPopupMaskClick");
        ON_POPUP_MASK_CLICK = lifecycleEnum25;
        LifecycleEnum[] lifecycleEnumArr = {lifecycleEnum, lifecycleEnum2, lifecycleEnum3, lifecycleEnum4, lifecycleEnum5, lifecycleEnum6, lifecycleEnum7, lifecycleEnum8, lifecycleEnum9, lifecycleEnum10, lifecycleEnum11, lifecycleEnum12, lifecycleEnum13, lifecycleEnum14, lifecycleEnum15, lifecycleEnum16, lifecycleEnum17, lifecycleEnum18, lifecycleEnum19, lifecycleEnum20, lifecycleEnum21, lifecycleEnum22, lifecycleEnum23, lifecycleEnum24, lifecycleEnum25};
        $VALUES = lifecycleEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleEnumArr);
    }

    public static LifecycleEnum valueOf(String str) {
        return (LifecycleEnum) Enum.valueOf(LifecycleEnum.class, str);
    }

    public LifecycleEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
