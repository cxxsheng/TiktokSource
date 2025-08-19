package com.bytedance.ies.bullet.service.base.lynx;

import X.AbstractC1526600pih;
import X.InterfaceC1526460piT;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public interface ILynxKitViewService extends InterfaceC1526460piT {
    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    /* synthetic */ boolean ensureViewCreated(String str);

    void listenPreserveDataChanged(Function1<Object, Unit> function1, boolean z);

    void load(byte[] bArr, String str);

    @Override // X.InterfaceC1526460piT
    /* synthetic */ void loadUri(String str, IBulletLifeCycle iBulletLifeCycle, String str2);

    void registerSecureService(AbstractC1526600pih abstractC1526600pih);

    void reloadTemplate();

    void reloadTemplateWithGlobalProps();

    void reloadTemplateWithGlobalProps(Map<String, ? extends Object> map);

    void resetData();

    void setPreCreate(boolean z);

    void updateScreenMetrics(int i, int i2);
}
