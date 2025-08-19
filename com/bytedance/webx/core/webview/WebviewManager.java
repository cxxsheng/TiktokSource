package com.bytedance.webx.core.webview;

import X.AbstractC822490W8e;
import X.C0W90;
import X.C0W91;
import X.C0WB1;
import X.C0WB2;
import android.content.Context;
import com.bytedance.webx.ContainerConfig;
import com.bytedance.webx.IContainer;
import com.bytedance.webx.event.EventManager;

/* loaded from: classes14.dex */
public class WebviewManager extends C0W90 {
    public final <T extends IContainer> T LIZJ(Context context, Class<T> cls) {
        return (T) super.createContainer(context, cls);
    }

    public final WebViewContainer LIZLLL(Context context, ContainerConfig containerConfig) {
        return super.createContainer(context, containerConfig);
    }

    public final WebViewContainer LJ(Context context, Class cls) {
        return (WebViewContainer) super.LIZIZ(context, cls);
    }

    @Override // X.C0W90
    public final <T extends IContainer> T LIZIZ(Context context, Class<T> cls) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "newContainer");
        if (abstractC822490W8eLIZIZ instanceof C0W91) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            T t2 = (T) ((C0W91) abstractC822490W8eLIZIZ).LJFF(context, cls);
            c0wb1.get().LIZ();
            return t2;
        }
        return (T) super.LIZIZ(context, cls);
    }

    @Override // X.C0W90
    public <T extends IContainer> T createContainer(Context context, Class<T> cls) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "createContainer");
        if (abstractC822490W8eLIZIZ instanceof C0W91) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            T t2 = (T) ((C0W91) abstractC822490W8eLIZIZ).LIZLLL(context, cls);
            c0wb1.get().LIZ();
            return t2;
        }
        return (T) super.createContainer(context, cls);
    }

    @Override // X.C0W90
    public WebViewContainer createContainer(Context context, ContainerConfig containerConfig) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "createContainer");
        if (abstractC822490W8eLIZIZ instanceof C0W91) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebViewContainer webViewContainerLJ = ((C0W91) abstractC822490W8eLIZIZ).LJ(context, containerConfig);
            c0wb1.get().LIZ();
            return webViewContainerLJ;
        }
        return super.createContainer(context, containerConfig);
    }
}
