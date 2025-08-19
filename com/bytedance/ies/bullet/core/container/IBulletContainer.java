package com.bytedance.ies.bullet.core.container;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IBulletContainer extends IReleasable {
    void addEventObserver(String str, List<String> list, List<? extends JSONObject> list2);

    void bind(String str);

    <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> cls);

    IBulletActivityWrapper getActivityWrapper();

    BulletContext getBulletContext();

    <T extends IBulletService> T getBulletService(Class<T> cls);

    Uri getCurrentUri();

    IKitViewService getKitView();

    Uri getProcessingUri();

    ContextProviderFactory getProviderFactory();

    SchemaModelUnion getSchemaModelUnion();

    <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> cls);

    String getSessionId();

    void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle);

    void onEnterBackground();

    void onEnterForeground();

    void onEvent(IEvent iEvent);

    void reLoadUri();

    void reload(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle);

    void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper);

    void setLoadingView(View view, int i, int i2, int i3, int i4, int i5);

    public static final class DefaultImpls {
        public static BulletContext getBulletContext(IBulletContainer iBulletContainer) {
            return null;
        }

        public static void onEnterBackground(IBulletContainer iBulletContainer) {
        }

        public static void onEnterForeground(IBulletContainer iBulletContainer) {
        }

        public static /* synthetic */ void loadUri$default(IBulletContainer iBulletContainer, Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    bundle = null;
                }
                if ((i & 4) != 0) {
                    iBulletLifeCycle = null;
                }
                iBulletContainer.loadUri(uri, bundle, iBulletLifeCycle);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUri");
        }

        public static /* synthetic */ void setLoadingView$default(IBulletContainer iBulletContainer, View view, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if (obj == null) {
                if ((i6 & 2) != 0) {
                    i = 17;
                }
                if ((i6 & 4) != 0) {
                    i2 = 0;
                }
                if ((i6 & 8) != 0) {
                    i3 = 0;
                }
                if ((i6 & 16) != 0) {
                    i4 = 0;
                }
                if ((i6 & 32) != 0) {
                    i5 = 0;
                }
                iBulletContainer.setLoadingView(view, i, i2, i3, i4, i5);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLoadingView");
        }
    }
}
