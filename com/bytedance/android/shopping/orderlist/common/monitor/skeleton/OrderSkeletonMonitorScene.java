package com.bytedance.android.shopping.orderlist.common.monitor.skeleton;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OrderSkeletonMonitorScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OrderSkeletonMonitorScene[] $VALUES;
    public static final OrderSkeletonMonitorScene SCENE_LAST_APP_BACKGROUND;
    public static final OrderSkeletonMonitorScene SCENE_LAST_PAGE_LEAVE;
    public static final OrderSkeletonMonitorScene SCENE_SKELETON_SHOW;
    public final int value;

    public static EnumEntries<OrderSkeletonMonitorScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OrderSkeletonMonitorScene[] values() {
        return (OrderSkeletonMonitorScene[]) $VALUES.clone();
    }

    static {
        OrderSkeletonMonitorScene orderSkeletonMonitorScene = new OrderSkeletonMonitorScene("SCENE_SKELETON_SHOW", 0, 0);
        SCENE_SKELETON_SHOW = orderSkeletonMonitorScene;
        OrderSkeletonMonitorScene orderSkeletonMonitorScene2 = new OrderSkeletonMonitorScene("SCENE_LAST_PAGE_LEAVE", 1, 1);
        SCENE_LAST_PAGE_LEAVE = orderSkeletonMonitorScene2;
        OrderSkeletonMonitorScene orderSkeletonMonitorScene3 = new OrderSkeletonMonitorScene("SCENE_LAST_APP_BACKGROUND", 2, 2);
        SCENE_LAST_APP_BACKGROUND = orderSkeletonMonitorScene3;
        OrderSkeletonMonitorScene[] orderSkeletonMonitorSceneArr = {orderSkeletonMonitorScene, orderSkeletonMonitorScene2, orderSkeletonMonitorScene3};
        $VALUES = orderSkeletonMonitorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orderSkeletonMonitorSceneArr);
    }

    public static OrderSkeletonMonitorScene valueOf(String str) {
        return (OrderSkeletonMonitorScene) Enum.valueOf(OrderSkeletonMonitorScene.class, str);
    }

    public OrderSkeletonMonitorScene(String str, int i, int i2) {
        this.value = i2;
    }
}
