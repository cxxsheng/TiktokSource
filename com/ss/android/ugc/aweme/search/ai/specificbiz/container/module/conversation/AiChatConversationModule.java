package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.conversation;

import X.C0ZHL;
import X.InterfaceC1207480hPz;
import X.InterfaceC891850Ys0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiChatConversationModule extends BaseModule {
    public final Map<String, Boolean> d = new LinkedHashMap();
    public final List<String> e = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ai_input", "revise_query", "ai_sug_bring", "ai_chat_click_select_words", "click_ai_button", "ai_search_sug", "voice_ai_chat_middle_page", "voice_ai_chat", "ai_pic_text_search", "long_press_voice_search"});
    public final Map<String, CachedStreamContent> f = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 677));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        ((LinkedHashMap) this.f).clear();
    }

    public final SearchAiStreamControlManageVM I0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return (SearchAiStreamControlManageVM) new ViewModelProvider(fragmentActivity).get(SearchAiStreamControlManageVM.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1207480hPz.class, new ALambdaS551S0200000_26(moduleContext, this, 48));
        }
    }
}
