package com.bytedance.ies.hunter.anniex.biz.service.lifecycle;

import X.InterfaceC1535520px5;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider;
import com.bytedance.android.anniex.lite.container.AnnieXLitePageContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HunterBizPageDelegateProvider implements IAnnieXLitePageDelegateProvider {
    @Override // com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider
    public final InterfaceC1535520px5 LJJIIJZLJL() {
        return new InterfaceC1535520px5() { // from class: X.0pxn
            public final /* synthetic */ C1535950pxm a = new C1535950pxm();
            public IContainer b;

            @Override // X.InterfaceC1535520px5
            public final void LIZJ() {
                this.a.LIZJ();
            }

            @Override // X.InterfaceC1535520px5
            public final void LJFF(DialogFragment dialogFragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.a.LJFF(dialogFragment, bundle);
            }

            @Override // X.InterfaceC1535520px5
            public final void LJI(Fragment fragment, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.a.LJI(fragment, bundle);
            }

            @Override // X.InterfaceC1535520px5
            public final AbstractC1539970q4G LJII(View rootView, AnnieXLitePageContainer iContainer) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(iContainer, "iContainer");
                return this.a.LJII(rootView, iContainer);
            }

            @Override // X.InterfaceC1535520px5
            public final void onActivityResult(int i, int i2, Intent intent) {
                this.a.getClass();
            }

            @Override // X.InterfaceC1535520px5
            public final void onRelease() {
                this.b = null;
            }

            @Override // X.InterfaceC1535520px5
            public final void LIZ(ContextProviderFactory contextProviderFactory) {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a.getClass();
            }

            @Override // X.InterfaceC1535520px5
            public final void LIZIZ(ContextProviderFactory contextProviderFactory) {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a.getClass();
            }

            @Override // X.InterfaceC1535520px5
            public final List<Object> LJIIIIZZ(Uri schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1535520px5
            public final void LJ(boolean z) {
                if (z) {
                    IContainer iContainer = this.b;
                    if (iContainer != null) {
                        iContainer.sendEvent(new IEvent() { // from class: X.0pxp
                            public final Object LIZ = new JSONObject();

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "viewAppear";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }
                        });
                        return;
                    }
                    return;
                }
                IContainer iContainer2 = this.b;
                if (iContainer2 == null) {
                    return;
                }
                iContainer2.sendEvent(new IEvent() { // from class: X.0pxq
                    public final Object LIZ = new JSONObject();

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "viewDisappear";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }
                });
            }

            @Override // X.InterfaceC1535520px5
            public final void LIZLLL(View rootView, IContainer iContainer, C1528280plP annieXContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(iContainer, "iContainer");
                Intrinsics.checkNotNullParameter(annieXContext, "annieXContext");
                this.b = iContainer;
            }
        };
    }
}
