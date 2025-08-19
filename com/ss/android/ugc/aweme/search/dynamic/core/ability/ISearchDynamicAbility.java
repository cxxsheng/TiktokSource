package com.ss.android.ugc.aweme.search.dynamic.core.ability;

import X.C893960YvP;
import X.InterfaceC894050YvY;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.lynx.tasm.LynxError;

/* loaded from: classes15.dex */
public interface ISearchDynamicAbility extends InterfaceC894050YvY {

    public interface IFactory {
        ISearchDynamicAbility create();

        String getName();

        int getScope();
    }

    void LJ(C893960YvP c893960YvP);

    void LJFF(C893960YvP c893960YvP);

    void LJII();

    void LJIIIZ(AnnieXLynxView annieXLynxView);

    String getName();

    void onDataUpdated(AnnieXLynxView annieXLynxView);

    void onFirstScreen(AnnieXLynxView annieXLynxView);

    void onLoadFailed(AnnieXLynxView annieXLynxView, String str);

    void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView);

    void onPageUpdate(AnnieXLynxView annieXLynxView);

    void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError);

    void onViewAttachedToWindow(View view);

    void onViewDetachedFromWindow(View view);

    void onViewRecycled();

    public static class DefaultFactory implements IFactory {
        public final int LIZ = 1;

        @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
        public final ISearchDynamicAbility create() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
        public final String getName() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
        public final int getScope() {
            return this.LIZ;
        }
    }
}
