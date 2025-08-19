package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.C1182750gm6;
import X.C1212290hXk;
import X.C1212310hXm;
import X.InterfaceC1217010hfM;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget.KiwiCreateViewContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public interface KiwiFruitHandler extends LifecycleObserver {
    public static final Companion Companion = Companion.$$INSTANCE;

    void changeFormat(View view, C1182750gm6 c1182750gm6);

    boolean checkKiwiMode(C1212290hXk c1212290hXk);

    boolean closeKiwiMode(Function1<? super C1212310hXm, Boolean> function1, Function1<? super C1212310hXm, Boolean> function12);

    InterfaceC1217010hfM getKiwiFruitHost();

    void hideKiwiSheetWindow();

    boolean needInterceptMobShow();

    boolean onBindData(C1212290hXk c1212290hXk, boolean z);

    void onChangeTheme(int i);

    View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, Function2<? super KiwiCreateViewContext, ? super ViewGroup, Unit> function2);

    void onLoadingStateChange();

    void reportMobPosition(int i);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final int getPeekMinHeight() {
            return KiwiFruitHandlerKt.LIZ;
        }
    }

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean closeKiwiMode$default(KiwiFruitHandler kiwiFruitHandler, Function1 function1, Function1 function12, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    function1 = null;
                }
                if ((i & 2) != 0) {
                    function12 = null;
                }
                return kiwiFruitHandler.closeKiwiMode(function1, function12);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeKiwiMode");
        }
    }
}
