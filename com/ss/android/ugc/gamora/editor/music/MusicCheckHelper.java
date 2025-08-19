package com.ss.android.ugc.gamora.editor.music;

import X.C1DWL;
import X.C2259771DQe;
import X.C2317371Fga;
import X.C710490RnA;
import X.InterfaceC716300RwX;
import X.InterfaceC716890RxU;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS29S0500000_17;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MusicCheckHelper {
    public static final MusicCheckHelper LIZ = new MusicCheckHelper();

    public static Pair LIZ(NLEModel nleModel, String str) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Iterator it = ((ArrayList) C710490RnA.LIZ(nleModel)).iterator();
        NLETrackSlot nLETrackSlot = null;
        NLETrack nLETrack = null;
        while (it.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it.next();
            NLETrackSlot nLETrackSlotLJJJJLL = nLETrack2.LJJJJLL(str);
            if (nLETrackSlotLJJJJLL != null) {
                nLETrack = nLETrack2;
                nLETrackSlot = nLETrackSlotLJJJJLL;
            }
        }
        return new Pair(nLETrackSlot, nLETrack);
    }

    public static void LIZIZ(VideoPublishEditModel mModel, InterfaceC716300RwX interfaceC716300RwX, EditMusicViewModel editMusicViewModel, InterfaceC716890RxU interfaceC716890RxU, Function0 suggestChangeMusic) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(suggestChangeMusic, "suggestChangeMusic");
        C2317371Fga.LJJIII.LJJIIZ();
        if (!DraftServiceOld.LIZ.LJIIJJI(Boolean.valueOf(VideoPublishEditModelExtKt.LIZLLL(mModel)))) {
            return;
        }
        if (mModel.getEditMusicModel().isLazyGetStreamMusicUrl()) {
            C2317371Fga.LJII.LJJIJL(mModel, new ALambdaS291S0300000_17(mModel, interfaceC716890RxU, interfaceC716300RwX, 26), new ALambdaS848S0100000_17(suggestChangeMusic, (Function0<Unit>) 998), new ALambdaS174S0400000_17(mModel, interfaceC716300RwX, editMusicViewModel, interfaceC716890RxU, 4));
        } else {
            C2317371Fga.LJII.LJIIZILJ(mModel, new ALambdaS174S0400000_17(mModel, interfaceC716300RwX, editMusicViewModel, interfaceC716890RxU, 5), new ALambdaS29S0500000_17(mModel, (VideoPublishEditModel) interfaceC716300RwX, (InterfaceC716300RwX) editMusicViewModel, (EditMusicViewModel) interfaceC716890RxU, (InterfaceC716890RxU) suggestChangeMusic, (Function0<Unit>) 1));
        }
    }

    public static void LIZJ(boolean z, CreationData creationData, final Function1 clearMusic, final Function1 musicInvalid, final Function1 musicChange) {
        final List arrayList;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(clearMusic, "clearMusic");
        Intrinsics.checkNotNullParameter(musicInvalid, "musicInvalid");
        Intrinsics.checkNotNullParameter(musicChange, "musicChange");
        if (!z) {
            AVMusic music = creationData.getEditorData().getAudioData().getMusic();
            if (music != null) {
                C2317371Fga.LJII.LJJIJLIJ(music, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.music.MusicCheckHelper$restoreInfiniDraftBgmAndAdvMusic$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                        List<String> listListOf;
                        bool.booleanValue();
                        String str2 = str;
                        Function1<List<String>, Unit> function1 = clearMusic;
                        if (str2 != null) {
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
                        } else {
                            listListOf = null;
                        }
                        function1.invoke(listListOf);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS534S0200000_9(musicInvalid, (Function1<? super List<String>, Unit>) music, (AVMusic) 108), new ALambdaS482S0200000_9(music, (AVMusic) musicChange, (Function1<? super List<? extends AVMusic>, Unit>) 261), null);
                return;
            }
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        AVMusic music2 = creationData.getEditorData().getAudioData().getMusic();
        if (music2 != null) {
            arrayList2.add(music2);
        }
        for (Music music3 : creationData.getAdvanceEditorModel().getMusicList()) {
            MusicBuzModel.Companion.getClass();
            arrayList2.add(C1DWL.LIZ(C2259771DQe.LIZ(music3)));
        }
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        if (((Boolean) MsuicSlardarCrashFix.LIZ.getValue()).booleanValue()) {
            arrayList = new CopyOnWriteArrayList();
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList2.iterator();
        final int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AVMusic aVMusic = (AVMusic) next;
            C2317371Fga.LJII.LJJIJLIJ(aVMusic, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.music.MusicCheckHelper$restoreInfiniDraftBgmAndAdvMusic$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                    bool.booleanValue();
                    String str2 = str;
                    if (str2 != null) {
                        arrayList3.add(str2);
                    }
                    return Unit.INSTANCE;
                }
            }, new ALambdaS537S0200000_12((List) arrayList4, (List<String>) aVMusic, (AVMusic) 102), new ALambdaS490S0200000_17(aVMusic, (AVMusic) arrayList, (List<AVMusic>) 416), new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.music.MusicCheckHelper$restoreInfiniDraftBgmAndAdvMusic$4$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (i == arrayList2.size() - 1) {
                        if (!arrayList3.isEmpty()) {
                            clearMusic.invoke(arrayList3);
                        }
                        if (!arrayList4.isEmpty()) {
                            musicInvalid.invoke(arrayList4);
                        }
                        if (!arrayList.isEmpty()) {
                            if (((Boolean) MsuicSlardarCrashFix.LIZ.getValue()).booleanValue()) {
                                MusicCheckHelper musicCheckHelper = MusicCheckHelper.LIZ;
                                Function1<List<? extends AVMusic>, Unit> function1 = musicChange;
                                List<AVMusic> list = arrayList;
                                synchronized (musicCheckHelper) {
                                    function1.invoke(list);
                                }
                            } else {
                                musicChange.invoke(arrayList);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            i = i2;
        }
    }
}
