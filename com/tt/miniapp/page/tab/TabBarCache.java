package com.tt.miniapp.page.tab;

import android.content.Context;
import com.tt.miniapp.page.AppbrandTabHost;
import com.tt.miniapp.page.AppbrandTabItem;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TabBarCache {
    public static AppbrandTabHost tabHost;
    public static final TabBarCache INSTANCE = new TabBarCache();
    public static final LinkedList<AppbrandTabItem> tabItems = new LinkedList<>();

    @JvmStatic
    public static final AppbrandTabHost getTabHost(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (INSTANCE) {
            AppbrandTabHost appbrandTabHost = tabHost;
            if (appbrandTabHost != null) {
                tabHost = null;
                return appbrandTabHost;
            }
            return new AppbrandTabHost(context);
        }
    }

    @JvmStatic
    public static final AppbrandTabItem getTabItem(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedList<AppbrandTabItem> linkedList = tabItems;
        synchronized (linkedList) {
            if (linkedList.size() > 0) {
                AppbrandTabItem appbrandTabItemRemoveFirst = linkedList.removeFirst();
                Intrinsics.checkNotNullExpressionValue(appbrandTabItemRemoveFirst, "tabItems.removeFirst()");
                return appbrandTabItemRemoveFirst;
            }
            return new AppbrandTabItem(context);
        }
    }

    @JvmStatic
    public static final void preload(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (INSTANCE) {
            if (tabHost == null) {
                tabHost = new AppbrandTabHost(context);
            }
        }
        LinkedList<AppbrandTabItem> linkedList = tabItems;
        synchronized (linkedList) {
            int size = 4 - linkedList.size();
            for (int i = 0; i < size; i++) {
                tabItems.addLast(new AppbrandTabItem(context));
            }
        }
    }
}
