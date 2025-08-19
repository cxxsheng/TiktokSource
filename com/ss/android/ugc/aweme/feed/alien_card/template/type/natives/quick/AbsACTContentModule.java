package com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick;

import X.C1226190huA;
import X.C1675280taV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.AbsAlienCardTemplateHolderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsACTContentModule extends QUIModule {
    public C1675280taV a;
    public AbsAlienCardTemplateHolderFactory b;

    public abstract View LJIIZILJ(Context context);

    public AbsACTContentModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory;
        C1675280taV c1675280taV = this.a;
        AbsAlienCardTemplateHolderFactory absAlienCardTemplateHolderFactory2 = null;
        if (c1675280taV != null) {
            absAlienCardTemplateHolderFactory = c1675280taV.LIZIZ;
        } else {
            absAlienCardTemplateHolderFactory = null;
        }
        if (absAlienCardTemplateHolderFactory == null) {
            return 8;
        }
        if (c1675280taV != null) {
            absAlienCardTemplateHolderFactory2 = c1675280taV.LIZIZ;
        }
        if (!Intrinsics.areEqual(absAlienCardTemplateHolderFactory2, this.b)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        C1226190huA c1226190huA;
        MutableLiveData<String> mutableLiveData;
        VideoItemParams videoItemParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        C1675280taV c1675280taV = this.a;
        if (c1675280taV != null && (c1226190huA = c1675280taV.LIZJ) != null && (mutableLiveData = c1226190huA.a) != null) {
            StringBuilder sb = new StringBuilder("PRE_CREATE: 获取预创建 native 业务 view: false, ");
            C1675280taV c1675280taV2 = this.a;
            String strRelease = null;
            if (c1675280taV2 != null && (videoItemParams = c1675280taV2.LIZLLL) != null && (aweme = videoItemParams.getAweme()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aid:");
                sb2.append(aweme.getAid());
                sb2.append(", businessId:");
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null) {
                    strRelease = feedEventCardInfo.businessId;
                }
                sb2.append(strRelease);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            mutableLiveData.setValue(sb.toString());
        }
        return LJIIZILJ(context);
    }
}
