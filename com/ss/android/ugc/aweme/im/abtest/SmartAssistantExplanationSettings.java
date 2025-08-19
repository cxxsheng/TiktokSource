package com.ss.android.ugc.aweme.im.abtest;

import X.C1293204v1;
import X.C1293404v3;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

@SettingsKey("im_smart_assistant_explanation")
/* loaded from: classes23.dex */
public final class SmartAssistantExplanationSettings {

    @Group(isDefault = true)
    public static final C1293204v1 LIZ = new C1293204v1("智能助手说明", "智能助手不好用？去设置", "https://leads.oceanengine.com/mobile/smart-assistant/index.html?should_full_screen=1&hide_nav_bar=1&from=im", CollectionsKt__CollectionsKt.listOf((Object[]) new C1293404v3[]{new C1293404v3("智能助手功能介绍", "基于托管机器人知识库和语义理解能力，根据用户消息展示辅助答案，在用户沉默期间展示辅助问题；根据客户输入框输入文字，匹配客户“关键词”和“快捷回复”语料作实时辅助，通过辅助人工咨询接待，提高接待效率和转化效果"), new C1293404v3("智能助手功能使用场景", "智能助手面向入驻一站式线索经营平台企业（分批次邀请），在私信和客服会话场景下生效。在PC会话管理-会话窗口实时辅助，也支持右侧辅助面板引用辅助问答；移动抖音私信场景下点击ActionBar-“智能助手”做实时展示，也支持输入框输入文字唤起输入联想内容"), new C1293404v3("如何提高智能助手的使用效果", "建议多关注采纳率指标，通过丰富“关键词”、“快捷回复”的语料提高输入联想辅助效果，通过自定义智能助手“辅助问”和“辅助答”提高接待的准确性")}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS298S0000000_2.get$arr$(131));
}
