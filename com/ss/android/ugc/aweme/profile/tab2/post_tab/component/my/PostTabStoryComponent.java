package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C039G;
import X.C0O4K;
import X.C2081007yn;
import X.C21629519e6;
import X.C2262741Daf;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class PostTabStoryComponent extends AbsPostTabComponent {
    public static final /* synthetic */ Collection f;
    public final List<C2081007yn> e = new ArrayList();

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(203, 0, TabPageState.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabStoryComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onStoryAwemeExchangeEvent(C2081007yn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PandaLog.LIZLLL("PostTabFragment2TAG", "onStoryAwemeExchangeEvent()");
        if (LJIJJLI() && event.LIZIZ != null && !((ArrayList) this.e).contains(event)) {
            ((ArrayList) this.e).add(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        AbsPostAwemeModel absPostAwemeModelOT;
        String str;
        if (i == 201) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 202) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
                return;
            }
            return;
        }
        if (i == 203 && !((ArrayList) this.e).isEmpty() && (absPostAwemeModelOT = oT()) != null) {
            List<Aweme> items = absPostAwemeModelOT.getItems();
            if (items != null) {
                for (Aweme aweme : items) {
                    if (C21629519e6.LJIILLIIL(aweme) && FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ("personal_homepage")) {
                        String aid = aweme.getAid();
                        Intrinsics.checkNotNull(aid);
                        if (!StringsKt__StringsKt.contains$default((CharSequence) aid, (CharSequence) "story_", false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("story_");
                            sb.append(aweme.getAid());
                            aweme.setAid(StringBuilderCache.release(sb));
                        }
                    }
                }
            }
            int size = ((ArrayList) this.e).size();
            for (int i2 = 0; i2 < size; i2++) {
                C2081007yn c2081007yn = (C2081007yn) ((ArrayList) this.e).get(i2);
                Aweme aweme2 = c2081007yn.LIZIZ;
                if (aweme2 != null) {
                    C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
                    if (c2262741DafLJJIFFI != null) {
                        str = c2262741DafLJJIFFI.LIZIZ;
                    } else {
                        str = null;
                    }
                    absPostAwemeModelOT.LJIILL(aweme2, str);
                    boolean zLJIJJ = absPostAwemeModelOT.LJIJJ(aweme2, c2081007yn.LIZJ, null);
                    boolean zLJJIIZI = absPostAwemeModelOT.LJJIIZI(aweme2, false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" StoryWrappedAwemeId: ");
                    sb2.append((String) null);
                    sb2.append("awemeId: ");
                    sb2.append(aweme2.getAid());
                    sb2.append(" delete: ");
                    sb2.append(zLJIJJ);
                    sb2.append(" insert: ");
                    sb2.append(zLJJIIZI);
                    StringBuilderCache.release(sb2);
                } else {
                    return;
                }
            }
            ((ArrayList) this.e).clear();
        }
    }
}
