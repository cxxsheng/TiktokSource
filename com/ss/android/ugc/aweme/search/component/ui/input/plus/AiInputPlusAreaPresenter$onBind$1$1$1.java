package com.ss.android.ugc.aweme.search.component.ui.input.plus;

import X.C1201500hGL;
import X.C1202650hIC;
import X.C1218180hhF;
import X.InterfaceC1202820hIT;
import android.graphics.Bitmap;
import android.net.Uri;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public /* synthetic */ class AiInputPlusAreaPresenter$onBind$1$1$1 extends FunctionReferenceImpl implements Function1<IFlowResult, Unit> {
    public AiInputPlusAreaPresenter$onBind$1$1$1(Object obj) {
        super(1, obj, AiInputPlusAreaPresenter.class, "pictureSelectedCallback", "pictureSelectedCallback(Lcom/ss/android/ugc/aweme/services/composer/IFlowResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IFlowResult iFlowResult) {
        invoke2(iFlowResult);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IFlowResult iFlowResult) {
        C1201500hGL c1201500hGLW;
        NextLiveData<Bitmap> nextLiveData;
        InterfaceC1202820hIT interfaceC1202820hIT;
        BaseAiInputPresenter baseAiInputPresenter = (BaseAiInputPresenter) this.receiver;
        baseAiInputPresenter.getClass();
        if (iFlowResult instanceof IMAlbumFlowResult) {
            C1202650hIC c1202650hICZ = baseAiInputPresenter.Z();
            if (c1202650hICZ != null && (interfaceC1202820hIT = c1202650hICZ.a) != null) {
                interfaceC1202820hIT.r();
            }
            List<AlbumFlowItem> result = ((IMAlbumFlowResult) iFlowResult).getResult();
            if ((!result.isEmpty()) && (c1201500hGLW = baseAiInputPresenter.W()) != null && (nextLiveData = c1201500hGLW.h) != null) {
                nextLiveData.setValue(C1218180hhF.LJII(Uri.parse(result.get(0).getUri())));
            }
        }
    }
}
