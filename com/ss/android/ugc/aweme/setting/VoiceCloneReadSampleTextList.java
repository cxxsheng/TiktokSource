package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("voice_clone_read_sample_text_list")
/* loaded from: classes13.dex */
public final class VoiceCloneReadSampleTextList {
    public static final VoiceCloneReadSampleTextList INSTANCE = new VoiceCloneReadSampleTextList();

    @Group(isDefault = true)
    public static final ArrayList<String> DEFAULT = CollectionsKt__CollectionsKt.arrayListOf("学会控制情绪、保持理智是我们一生的修行。要知道这个世界不是你说了算，更不会因为你的任性而为你让路！");
    public static final Lazy list$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(879));

    @JvmStatic
    public static /* synthetic */ void getList$annotations() {
    }

    public final ArrayList<String> getDEFAULT() {
        return DEFAULT;
    }

    public static final ArrayList<String> getList() {
        return (ArrayList) list$delegate.getValue();
    }
}
