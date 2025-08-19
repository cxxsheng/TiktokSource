package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;

/* loaded from: classes34.dex */
public interface IExternalButton extends IBaseExternalButton {

    /* loaded from: classes35.dex */
    public static final class DefaultImpls {
        public static void onShow(IExternalButton iExternalButton, ToolbarMatchInterface toolbarMatchInterface) {
        }

        public static boolean onTriggerAnimation(IExternalButton iExternalButton, long j) {
            return false;
        }
    }

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ View getView();

    void onBehaviorUpdate(String str);

    /* synthetic */ void onHide();

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onLoad();

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onShow();

    void onShow(ToolbarMatchInterface toolbarMatchInterface);

    boolean onTriggerAnimation(long j);

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onUnload();

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onViewAttached(Rect rect);

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onViewDetached();

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onViewWillAttach(Rect rect);

    @Override // X.InterfaceC1447650nfM
    /* synthetic */ void onViewWillDetach();
}
