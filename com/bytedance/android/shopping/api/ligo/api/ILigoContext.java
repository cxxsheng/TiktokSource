package com.bytedance.android.shopping.api.ligo.api;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.api.ligo.api.property.GlobalPropertyHolder;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyProvider;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes43.dex */
public interface ILigoContext<T extends ILigoContainerAbility> {
    void addEventListener(ILigoEventListener iLigoEventListener);

    <T> void addGlobalPropertyChangeListener(String str, IGlobalPropertyChangeListener<T> iGlobalPropertyChangeListener, String str2, boolean z);

    ILigoComponentHandler<T> createHandler();

    Map<String, GlobalPropertyHolder<?>> getGlobalProperties();

    <T> T getGlobalProperty(String str);

    boolean loadLigo(String str, View view);

    boolean loadLigoBatch(Map<String, ? extends View> map);

    <T> void putGlobalProperty(String str, IGlobalPropertyProvider<T> iGlobalPropertyProvider, String str2);

    <T> void putGlobalProperty(String str, T t2, String str2);

    void registerHybridEvent(String str, String str2);

    void registerTokenView(String str, ViewGroup viewGroup, View view);

    void removeEventListener(ILigoEventListener iLigoEventListener);

    <T> void removeGlobalPropertyChangeListener(String str, IGlobalPropertyChangeListener<T> iGlobalPropertyChangeListener, String str2);

    void sendEvent(LigoEvent ligoEvent);

    void setLoadLigoBatchListener(Function1<? super List<String>, Unit> function1);

    void setUnloadLigoBatchListener(Function1<? super List<String>, Unit> function1);

    View unloadLigo(String str);

    List<View> unloadLigoBatch(List<String> list);

    public static final class DefaultImpls {
        public static /* synthetic */ void addGlobalPropertyChangeListener$default(ILigoContext iLigoContext, String str, IGlobalPropertyChangeListener iGlobalPropertyChangeListener, String str2, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z = false;
                }
                iLigoContext.addGlobalPropertyChangeListener(str, iGlobalPropertyChangeListener, str2, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addGlobalPropertyChangeListener");
        }
    }
}
