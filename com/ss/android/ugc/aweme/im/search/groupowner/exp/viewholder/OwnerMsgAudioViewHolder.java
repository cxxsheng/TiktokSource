package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1754270vdu;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OwnerMsgAudioViewHolder extends OwnerMsgBaseViewHolder {
    public static final /* synthetic */ int h = 0;
    public final Lazy f;
    public final Lazy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgAudioViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 579));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 580));
    }

    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    public final void h2(Message msg) {
        int i;
        AudioContent audioContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.h2(msg);
        View view = (View) this.f.getValue();
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.drawable.im_bg_imbubble_radius_12;
        } else {
            i = R.drawable.im_bg_action_bar_younger;
        }
        view.setBackgroundResource(i);
        Object contentObj = msg.getContentObj();
        if (contentObj == null) {
            contentObj = msg.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
        }
        if ((contentObj instanceof AudioContent) && (audioContent = (AudioContent) contentObj) != null) {
            long j = audioContent.duration / 1000;
            TextView textView = (TextView) this.g.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append('\"');
            textView.setText(StringBuilderCache.release(sb));
        }
    }
}
