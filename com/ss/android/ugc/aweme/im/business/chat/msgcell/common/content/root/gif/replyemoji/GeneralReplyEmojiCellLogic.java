package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji;

import X.AbstractC1705450uNA;
import X.AbstractC1707310uQA;
import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1705440uN9;
import X.C1705510uNG;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GeneralReplyEmojiCellLogic extends AbsCellLogic<GeneralReplyEmojiState, GeneralReplyEmojiCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public Disposable disposable;
    public final Lazy emojiListViewModel$delegate;
    public final Function1<AbstractC1707310uQA, Unit> handleClick;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        super.asyncUpdateState();
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    public final void dismiss() {
        setState(AFLambdaS392S0000000_34.get$arr$(170));
    }

    public final C1705510uNG getEmojiListViewModel() {
        return (C1705510uNG) this.emojiListViewModel$delegate.getValue();
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GeneralReplyEmojiCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 18));
    }

    public final void setState(C1705440uN9 c1705440uN9) {
        if (c1705440uN9 != null) {
            setState(new ALambdaS507S0200000_34(this, c1705440uN9, 71));
        } else {
            dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GeneralReplyEmojiCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.emojiListViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 484));
        this.handleClick = new ALambdaS918S0100000_34(this, 590);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Observable<C1705440uN9> observableError;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        C1705510uNG emojiListViewModel = getEmojiListViewModel();
        SessionInfo sessionInfo = getSessionInfo();
        Message message = getCurrentMessage();
        emojiListViewModel.getClass();
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        if (emojiListViewModel.bl1(sessionInfo) && emojiListViewModel.al1(message, sessionInfo)) {
            observableError = emojiListViewModel.Zk1(message);
        } else {
            IMLog2.LJIIJ(IMModuleTag.EMOJI, "GeneralReplyEmojiViewModel observe not show", null);
            observableError = Observable.error(new EmptyException("should not show"));
            Intrinsics.checkNotNull(observableError);
        }
        Intrinsics.checkNotNullParameter(observableError, "<this>");
        Observable<C1705440uN9> observableDoOnNext = observableError.doOnNext(new AConsumerS121S0100000_34(new ALambdaS257S0300000_34(message, (Message) emojiListViewModel, (AbstractC1705450uNA<C1705440uN9>) sessionInfo, (SessionInfo) 14), 52));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        this.disposable = observableDoOnNext.subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 591), 51), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 592), 51));
    }
}
