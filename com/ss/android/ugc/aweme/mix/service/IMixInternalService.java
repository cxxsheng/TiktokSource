package com.ss.android.ugc.aweme.mix.service;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import java.util.List;

/* loaded from: classes6.dex */
public interface IMixInternalService {
    boolean LIZ(Aweme aweme, TextView textView, boolean z);

    String LIZIZ(MixStruct mixStruct);

    void LIZJ(Context context, MixVideoParam mixVideoParam, Aweme aweme, List<? extends Aweme> list, MixPageConfig mixPageConfig);

    boolean LIZLLL();

    void LJ(FragmentActivity fragmentActivity, MixStruct mixStruct);

    boolean LJFF(Aweme aweme, DuxTextView duxTextView);

    boolean LJI(Aweme aweme);

    SpannableStringBuilder LJII(Aweme aweme, Context context, String str, Integer num);
}
