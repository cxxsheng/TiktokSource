package com.ss.android.ugc.aweme.services.share_story.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DynamicLayoutExtKt {
    public static final <T extends View> T findViewById(DynamicLayout dynamicLayout, String targetId) {
        ViewContainer container;
        Intrinsics.checkNotNullParameter(dynamicLayout, "<this>");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        if (dynamicLayout.getContainer() == null || (container = dynamicLayout.getContainer()) == null) {
            return null;
        }
        return (T) findViewById(container, targetId);
    }

    public static final <T extends View> List<T> findAllView(ViewContainer viewContainer, Class<T> clazz) {
        List listFindAllView;
        Intrinsics.checkNotNullParameter(viewContainer, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<View> subviews = viewContainer.getSubviews();
        if (subviews == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (View view : subviews) {
            if (Intrinsics.areEqual(view.getClass(), clazz)) {
                arrayList.add(view);
            } else if ((view instanceof ViewContainer) && (listFindAllView = findAllView((ViewContainer) view, clazz)) != null) {
                arrayList.addAll(listFindAllView);
            }
        }
        return arrayList;
    }

    public static final <T extends View> T findViewById(ViewContainer viewContainer, String targetId) {
        T t2;
        Intrinsics.checkNotNullParameter(viewContainer, "<this>");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        List<View> subviews = viewContainer.getSubviews();
        if (subviews != null && (!subviews.isEmpty())) {
            int size = subviews.size();
            for (int i = 0; i < size; i++) {
                T t3 = (T) subviews.get(i);
                if (Intrinsics.areEqual(t3.getId(), targetId)) {
                    return t3;
                }
                if ((t3 instanceof ViewContainer) && (t2 = (T) findViewById((ViewContainer) t3, targetId)) != null) {
                    return t2;
                }
            }
            return null;
        }
        return null;
    }
}
