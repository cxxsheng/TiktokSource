package com.ss.android.ugc.aweme.im.business.chat.feature.draft;

import X.C1716740ufN;
import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import X.InterfaceC1719440ujj;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.SubDraftTitleComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public interface DraftApi extends ExposeApi, InterfaceC1719440ujj {
    @Deprecated(message = "view绑定，临时方案，后续应该彻底拆分SubDraftTitleComponent,重构后inputDrawerUI 不再使用")
    void attachComponent(SubDraftTitleComponent subDraftTitleComponent);

    @Override // X.InterfaceC1719440ujj
    /* synthetic */ void clear();

    /* synthetic */ void clearReference();

    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注input的clearText行为")
    /* synthetic */ void clearText();

    @Override // X.InterfaceC1719440ujj
    /* synthetic */ boolean draftContentIsEmpty();

    C1716740ufN getDraftResult();

    @Override // X.InterfaceC1719440ujj
    @Deprecated(message = "引用回复的逻辑，收敛在了refMsgApi里，draft不要区分这些类型，draft只做好草稿的职责即可，见DraftServiceManager")
    /* synthetic */ Message getReferMessage();

    @Override // X.InterfaceC1719440ujj
    @Deprecated(message = "重构后的版本中，这里只管draft草稿，不需要关注refrenceInfo的行为")
    /* synthetic */ MsgRefInfoWrapper getReferenceInfo();

    @Deprecated(message = "初始化能力设计更新")
    void initDraft(Function1<? super C1716740ufN, Unit> function1);

    void initDraft(Function2<? super C1716740ufN, ? super Message, Unit> function2);

    @Deprecated(message = "非必要，在重构input的实现类中不再用")
    void initRecommendQuestion(Function1<? super String, Unit> function1);

    @Deprecated(message = "重构后组件 DraftServiceLogic 不再使用")
    void initSubDraftTitle();

    void saveDraft(CharSequence charSequence, List<C1717130ug0> list, C1717210ug8 c1717210ug8, C1717200ug7 c1717200ug7, C1717220ug9 c1717220ug9);
}
