package com.bytedance.ies.bullet.service.base;

import X.AbstractC1523490pdg;
import X.InterfaceC895170YxM;
import android.view.View;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface IKitViewService {
    void destroy(boolean z);

    boolean ensureViewCreated();

    boolean ensureViewCreated(String str);

    IServiceToken getContext();

    InterfaceC895170YxM getContextProviderFactory();

    KitType getKitType();

    AbstractC1523490pdg getKitViewCallback();

    SccConfig.SccLevel getSccLevel();

    String getSdkVersion();

    String getSessionId();

    String getViewTag();

    void load(String str, ILoadUriListener iLoadUriListener);

    boolean onBackPressed();

    void onHide();

    void onShow();

    View realView();

    void reload();

    void reloadCurrentUrl();

    void renderSSR(byte[] bArr, String str, Map<String, ? extends Object> map);

    void renderSSRHydrate(byte[] bArr, String str, Map<String, ? extends Object> map);

    void sendEvent(String str, Object obj);

    void sendEvent(String str, Object obj, boolean z);

    void setContext(IServiceToken iServiceToken);

    void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM);

    void setKitType(KitType kitType);

    void setKitViewCallback(AbstractC1523490pdg abstractC1523490pdg);

    void triggerBlankDetect();

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    public static final class DefaultImpls {
        public static boolean ensureViewCreated(IKitViewService iKitViewService, String schemaUrl) {
            Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
            return true;
        }

        public static /* synthetic */ void destroy$default(IKitViewService iKitViewService, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iKitViewService.destroy(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
        }

        public static /* synthetic */ void load$default(IKitViewService iKitViewService, String str, ILoadUriListener iLoadUriListener, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    iLoadUriListener = null;
                }
                iKitViewService.load(str, iLoadUriListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
    }
}
