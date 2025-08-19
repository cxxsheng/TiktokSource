package com.ss.android.ugc.aweme.hotsoon.flame.api;

import X.C1166630gM6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FlameServiceDefault implements IFlameService {
    public boolean canSendFlame(Aweme aweme) {
        return true;
    }

    public void clearFlameOhrKeva() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public PublishCallback createPublishTaskCallback() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public Map<String, Class<?>> getFlameTaskExecutors() {
        return null;
    }

    public View getFlameTaskNoticeView(Context context, Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public MutableLiveData<C1166630gM6> getTaskStartSearchData() {
        return null;
    }

    public void initFlameTaskManager() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public boolean isBlockIncentiveSendEntrance() {
        return false;
    }

    public boolean isForbiddenShowFlame(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public void sendClickFlameBoardEntranceEvent(String str, String str2, String str3, String str4, String str5) {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public void sendFlame(HashMap<String, String> params, boolean z, Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public BaseComponentGroup<ViewModel> getFlameComponentGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.0VfZ
        };
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public QUIModule getFeedFlameIncomeTipsModule(int i) {
        return new QUIModule() { // from class: com.ss.android.ugc.aweme.hotsoon.flame.api.FlameServiceDefault.getFeedFlameIncomeTipsModule.1
            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "FlameServiceDefault$getFeedFlameIncomeTipsModule$1";
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final View onCreateView(Context context, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FrameLayout(context);
            }
        };
    }

    public Map<String, BridgeMethod> getBridges(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.flame.api.IFlameService
    public QUIModule getFeedSendFlameModule(int i, int i2) {
        return new QUIModule() { // from class: com.ss.android.ugc.aweme.hotsoon.flame.api.FlameServiceDefault.getFeedSendFlameModule.1
            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "FlameServiceDefault$getFeedSendFlameModule$1";
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final View onCreateView(Context context, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new FrameLayout(context);
            }
        };
    }
}
