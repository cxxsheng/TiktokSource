package com.bytedance.ies.ugc.aweme.classroom.note.list;

import X.C20792016Hr;
import X.C843710WwY;
import X.C843850Wwm;
import X.C844100WxB;
import X.C844110WxC;
import X.C844120WxD;
import X.C844130WxE;
import X.C844150WxG;
import X.C844180WxJ;
import X.C845180Wyv;
import X.C845580WzZ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.ClassroomSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceRange;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class LynxContainerFragment extends AbsFragment {
    public static final /* synthetic */ int r = 0;
    public final ViewModelLazy c;
    public final ViewModelLazy d;
    public final ViewModelLazy e;
    public final ViewModelLazy f;
    public final ViewModelLazy g;
    public final Lazy h;
    public boolean j;
    public final LynxContainerFragment$openPicturePreviewJsSubscriber$1 k;
    public final C844100WxB l;

    /* renamed from: m, reason: collision with root package name */
    public final C844110WxC f7639m;
    public final C844150WxG n;
    public final C844130WxE o;
    public HunterContainerView p;
    public final Lazy q;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/note/list/LynxContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LynxContainerFragment";
    }

    public final NoteOperationViewModel getNoteOperationViewModel() {
        return (NoteOperationViewModel) this.c.getValue();
    }

    public final OrientationType getVideoOrientation() {
        OrientationType videoOrientation;
        OpenNotePage.OpenNoteListPage openNoteListPageUV = uV();
        if (openNoteListPageUV == null || (videoOrientation = openNoteListPageUV.getVideoOrientation()) == null) {
            return OrientationType.HALF_SCREEN;
        }
        return videoOrientation;
    }

    public final OpenNotePage.OpenNoteListPage uV() {
        return (OpenNotePage.OpenNoteListPage) this.q.getValue();
    }

    public final NotePageType vV() {
        OpenNotePage.OpenNoteListPage openNoteListPageUV = uV();
        if (openNoteListPageUV != null) {
            return openNoteListPageUV.getNotePageType();
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        NotePageType notePageTypeVV = vV();
        if (notePageTypeVV != null) {
            C844120WxD.LJFF(notePageTypeVV, ((C843710WwY) this.g.getValue()).Zk1());
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ViewGroup viewGroup;
        HunterContainerView hunterContainerView = this.p;
        if (hunterContainerView != null) {
            hunterContainerView.unregisterListener("openPicturePreview", this.k);
        }
        HunterContainerView hunterContainerView2 = this.p;
        if (hunterContainerView2 != null) {
            hunterContainerView2.unregisterListener("openNotePage", this.l);
        }
        HunterContainerView hunterContainerView3 = this.p;
        if (hunterContainerView3 != null) {
            hunterContainerView3.unregisterListener("buildNotePage", this.f7639m);
        }
        HunterContainerView hunterContainerView4 = this.p;
        if (hunterContainerView4 != null) {
            hunterContainerView4.unregisterListener("closeNotePage", this.n);
        }
        HunterContainerView hunterContainerView5 = this.p;
        if (hunterContainerView5 != null) {
            hunterContainerView5.unregisterListener("jumpVideoToCurrentTime", this.o);
        }
        HunterContainerView hunterContainerView6 = this.p;
        ViewParent parent = null;
        if (hunterContainerView6 != null) {
            parent = hunterContainerView6.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.p);
        }
        super.onDestroyView();
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment$openPicturePreviewJsSubscriber$1] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0WxB] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0WxC] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0WxG] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0WxE] */
    public LynxContainerFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.c = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.d = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C844180WxJ.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.e = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.f = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.g = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 175));
        this.k = new JsEventSubscriber() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment$openPicturePreviewJsSubscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                XDynamic xDynamic;
                XReadableArray xReadableArrayAsArray;
                List<Object> list;
                int iAsInt;
                String strLIZJ;
                XDynamic xDynamic2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "openPicturePreview") && (params = jsEvent.getParams()) != null && (xDynamic = params.get("imageUrlList")) != null && (xReadableArrayAsArray = xDynamic.asArray()) != null && (list = xReadableArrayAsArray.toList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (xDynamic2 = params2.get("index")) != null) {
                        iAsInt = xDynamic2.asInt();
                    } else {
                        iAsInt = 0;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LynxContainerFragment lynxContainerFragment = this.a;
                    linkedHashMap.putAll(((C843710WwY) lynxContainerFragment.g.getValue()).Zk1());
                    NotePageType notePageTypeVV = lynxContainerFragment.vV();
                    if (notePageTypeVV != null) {
                        strLIZJ = C843850Wwm.LIZJ(notePageTypeVV);
                    } else {
                        strLIZJ = "";
                    }
                    linkedHashMap.put("note_page", strLIZJ);
                    Context context = this.a.getContext();
                    if (context != null) {
                        LynxContainerFragment lynxContainerFragment2 = this.a;
                        C20792016Hr c20792016Hr = C20792016Hr.LIZ;
                        ALambdaS851S0100000_20 aLambdaS851S0100000_202 = new ALambdaS851S0100000_20(lynxContainerFragment2, 176);
                        ALambdaS851S0100000_20 aLambdaS851S0100000_203 = new ALambdaS851S0100000_20(lynxContainerFragment2, 177);
                        c20792016Hr.getClass();
                        C20792016Hr.LIZ(context, arrayList, iAsInt, aLambdaS851S0100000_202, aLambdaS851S0100000_203, linkedHashMap);
                    }
                }
            }
        };
        this.l = new JsEventSubscriber() { // from class: X.0WxB
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                int iAsInt;
                String strAsString;
                XDynamic xDynamic;
                XDynamic xDynamic2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "openNotePage")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (xDynamic2 = params.get("notePageType")) != null) {
                        iAsInt = xDynamic2.asInt();
                    } else {
                        iAsInt = 0;
                    }
                    NotePageType notePageType = NotePageType.MyNotePage;
                    if (iAsInt == notePageType.getValue()) {
                        NoteOperationViewModel noteOperationViewModel = this.a.getNoteOperationViewModel();
                        OrientationType videoOrientation = this.a.getVideoOrientation();
                        NoteOperationViewModel noteOperationViewModel2 = this.a.getNoteOperationViewModel();
                        OpenNotePage.OpenNoteListPage openNoteListPageUV = this.a.uV();
                        noteOperationViewModel2.getClass();
                        LessonState lessonStateHl1 = NoteOperationViewModel.hl1(openNoteListPageUV);
                        String strYk1 = ((ClassroomCourseInfoViewModel) this.a.f.getValue()).Yk1();
                        noteOperationViewModel.getClass();
                        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
                        noteOperationViewModel.ll1(notePageType, videoOrientation, false, lessonStateHl1, strYk1, strYk1, new ServiceRange(0L, 0L), 1);
                        return;
                    }
                    if (iAsInt == NotePageType.NoteEditPage.getValue()) {
                        if (((C844180WxJ) this.a.d.getValue()).al1(((ClassroomPageState) ((BaseStateViewModel) this.a.e.getValue()).hl1()).getCurrentLesson())) {
                            Context context = this.a.getContext();
                            if (context != null) {
                                DuxToast.showText(context, "笔记数量已达上限");
                                return;
                            }
                            return;
                        }
                        FragmentActivity activity = this.a.getActivity();
                        if (activity == null) {
                            return;
                        }
                        LynxContainerFragment lynxContainerFragment = this.a;
                        lynxContainerFragment.getNoteOperationViewModel().kl1(lynxContainerFragment.getVideoOrientation(), activity);
                        return;
                    }
                    if (iAsInt == NotePageType.AllNotePage.getValue()) {
                        NoteOperationViewModel noteOperationViewModel3 = this.a.getNoteOperationViewModel();
                        OrientationType videoOrientation2 = this.a.getVideoOrientation();
                        NoteOperationViewModel noteOperationViewModel4 = this.a.getNoteOperationViewModel();
                        OpenNotePage.OpenNoteListPage openNoteListPageUV2 = this.a.uV();
                        noteOperationViewModel4.getClass();
                        noteOperationViewModel3.il1(videoOrientation2, NoteOperationViewModel.hl1(openNoteListPageUV2), ((ClassroomCourseInfoViewModel) this.a.f.getValue()).Yk1());
                        return;
                    }
                    NotePageType notePageType2 = NotePageType.OtherNotePage;
                    if (iAsInt != notePageType2.getValue()) {
                        return;
                    }
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (xDynamic = params2.get("userId")) != null) {
                        strAsString = xDynamic.asString();
                    } else {
                        strAsString = null;
                    }
                    NoteOperationViewModel noteOperationViewModel5 = this.a.getNoteOperationViewModel();
                    OrientationType videoOrientation3 = this.a.getVideoOrientation();
                    NoteOperationViewModel noteOperationViewModel6 = this.a.getNoteOperationViewModel();
                    OpenNotePage.OpenNoteListPage openNoteListPageUV3 = this.a.uV();
                    noteOperationViewModel6.getClass();
                    LessonState lessonStateHl12 = NoteOperationViewModel.hl1(openNoteListPageUV3);
                    String strYk12 = ((ClassroomCourseInfoViewModel) this.a.f.getValue()).Yk1();
                    noteOperationViewModel5.getClass();
                    Intrinsics.checkNotNullParameter(videoOrientation3, "videoOrientation");
                    noteOperationViewModel5.ll1(notePageType2, videoOrientation3, false, lessonStateHl12, strAsString, strYk12, new ServiceRange(0L, 0L), 1);
                }
            }
        };
        this.f7639m = new JsEventSubscriber() { // from class: X.0WxC
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "buildNotePage")) {
                    if (((C844180WxJ) this.a.d.getValue()).al1(((ClassroomPageState) ((BaseStateViewModel) this.a.e.getValue()).hl1()).getCurrentLesson())) {
                        Context context = this.a.getContext();
                        if (context != null) {
                            DuxToast.showText(context, "笔记数量已达上限");
                            return;
                        }
                        return;
                    }
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        LynxContainerFragment lynxContainerFragment = this.a;
                        lynxContainerFragment.getNoteOperationViewModel().kl1(lynxContainerFragment.getVideoOrientation(), activity);
                    }
                }
            }
        };
        this.n = new JsEventSubscriber() { // from class: X.0WxG
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "closeNotePage")) {
                    this.a.getNoteOperationViewModel().ml1(this.a.getVideoOrientation());
                }
            }
        };
        this.o = new JsEventSubscriber() { // from class: X.0WxE
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                XDynamic xDynamic;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "jumpVideoToCurrentTime") && (params = jsEvent.getParams()) != null && (xDynamic = params.get("videoTime")) != null) {
                    int iAsInt = xDynamic.asInt();
                    InterfaceC844030Wx4 interfaceC844030Wx4 = (InterfaceC844030Wx4) this.a.h.getValue();
                    if (interfaceC844030Wx4 != null) {
                        interfaceC844030Wx4.LIZ(iAsInt);
                    }
                }
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 174));
        ClassroomSettings.KnowledgeSchema knowledgeSchema = ClassroomSettings.INSTANCE.getKnowledgeSchema();
        if (knowledgeSchema != null) {
            knowledgeSchema.getNoteSchema();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        OpenNotePage.OpenNoteListPage openNoteListPageUV;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        HunterContainerView hunterContainerView = this.p;
        if (hunterContainerView == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HunterContainerView hunterContainerView2 = new HunterContainerView(context, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hunterContainerView2, new ViewGroup.LayoutParams(-1, -1));
            this.p = hunterContainerView2;
            viewGroup.addView(hunterContainerView2);
            HunterContainerView hunterContainerView3 = this.p;
            if (hunterContainerView3 != null && (openNoteListPageUV = uV()) != null) {
                Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://lynxview/?surl=https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/ies/ep/resource/knowledge_service_lynx/take_notes_card/template.js&channel=knowledge_service_lynx&bundle=take_notes_card/template.js").buildUpon().appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).appendQueryParameter("trans_status_bar", ProfileManager.VERSION).appendQueryParameter("enable_prefetch", ProfileManager.VERSION);
                builderAppendQueryParameter.appendQueryParameter("note_type", String.valueOf(openNoteListPageUV.getNotePageType().getValue()));
                if (openNoteListPageUV.getVideoOrientation() == OrientationType.LANDSCAPE_FULL_SCREEN) {
                    str = "true";
                } else {
                    str = "false";
                }
                builderAppendQueryParameter.appendQueryParameter("is_landscape", str);
                String videoGroupId = openNoteListPageUV.getVideoGroupId();
                if (videoGroupId != null) {
                    builderAppendQueryParameter.appendQueryParameter("video_group_id", videoGroupId);
                }
                String lessonId = openNoteListPageUV.getLessonId();
                if (lessonId != null) {
                    builderAppendQueryParameter.appendQueryParameter("lesson_id", lessonId);
                }
                Integer videoDuration = openNoteListPageUV.getVideoDuration();
                if (videoDuration != null) {
                    builderAppendQueryParameter.appendQueryParameter("video_duration", String.valueOf(videoDuration.intValue()));
                }
                String userId = openNoteListPageUV.getUserId();
                if (userId != null) {
                    builderAppendQueryParameter.appendQueryParameter("user_id", userId);
                }
                String curUserId = openNoteListPageUV.getCurUserId();
                if (curUserId != null) {
                    builderAppendQueryParameter.appendQueryParameter("owner_user_id", curUserId);
                }
                ServiceRange forecastSegment = openNoteListPageUV.getForecastSegment();
                if (forecastSegment != null) {
                    builderAppendQueryParameter.appendQueryParameter("offset_from", String.valueOf(forecastSegment.getFrom()));
                    builderAppendQueryParameter.appendQueryParameter("offset_to", String.valueOf(forecastSegment.getTo()));
                }
                builderAppendQueryParameter.appendQueryParameter("order_type", String.valueOf(openNoteListPageUV.getOrderType()));
                builderAppendQueryParameter.appendQueryParameter("cursor", "0");
                builderAppendQueryParameter.appendQueryParameter("source_page", "ep_video_lesson_detail");
                builderAppendQueryParameter.appendQueryParameter("is_first_card", String.valueOf(openNoteListPageUV.isFirstCard()));
                Intrinsics.checkNotNull(builderAppendQueryParameter);
                HashMap<String, String> mapZk1 = ((C843710WwY) this.g.getValue()).Zk1();
                for (String str2 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"teacher_id", "teacher_name", "lesson_name", "course_id", "if_bought", "direction", "lesson_video_duration", "course_name"})) {
                    String str3 = mapZk1.get(str2);
                    if (str3 != null) {
                        builderAppendQueryParameter.appendQueryParameter(str2, str3);
                    }
                }
                Uri uriBuild = builderAppendQueryParameter.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                HunterContainerView.bind$default(hunterContainerView3, uriBuild, null, null, null, 14, null);
            }
        } else {
            viewGroup.addView(hunterContainerView);
        }
        HunterContainerView hunterContainerView4 = this.p;
        if (hunterContainerView4 != null) {
            hunterContainerView4.registerListener("openPicturePreview", this.k);
        }
        HunterContainerView hunterContainerView5 = this.p;
        if (hunterContainerView5 != null) {
            hunterContainerView5.registerListener("openNotePage", this.l);
        }
        HunterContainerView hunterContainerView6 = this.p;
        if (hunterContainerView6 != null) {
            hunterContainerView6.registerListener("buildNotePage", this.f7639m);
        }
        HunterContainerView hunterContainerView7 = this.p;
        if (hunterContainerView7 != null) {
            hunterContainerView7.registerListener("closeNotePage", this.n);
        }
        HunterContainerView hunterContainerView8 = this.p;
        if (hunterContainerView8 != null) {
            hunterContainerView8.registerListener("jumpVideoToCurrentTime", this.o);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d06b9, viewGroup, false);
    }
}
