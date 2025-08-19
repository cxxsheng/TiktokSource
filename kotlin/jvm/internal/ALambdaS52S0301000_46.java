package kotlin.jvm.internal;

import X.C1671700tUj;
import X.C1AWD;
import X.C2184731AVo;
import X.C2184761AVr;
import X.C2186131AaO;
import X.C2186711AbK;
import X.C2186741AbN;
import X.C2187041Abr;
import X.C2187091Abw;
import X.C2187141Ac1;
import X.C2193441AmB;
import X.InterfaceC1671720tUl;
import X.InterfaceC2186101AaL;
import X.InterfaceC2186311Aag;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.EmotionData;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigUpdaterResponse;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.LuckyCatRequestException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS52S0301000_46 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0301000_46 aLambdaS52S0301000_46, Object obj) {
        String aid;
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS52S0301000_46.l0;
        User userLJFF = c2184761AVr.LJFF();
        Intrinsics.checkNotNull(userLJFF);
        String uid = userLJFF.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        goldInteractionBaseViewModel.fl1(aweme, c2184761AVr, uid, false, aLambdaS52S0301000_46.i3);
        ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).b.postValue(Boolean.FALSE);
        ((C2184761AVr) aLambdaS52S0301000_46.l0).LJIIIIZZ(1);
        Function1 function1 = (Function1) aLambdaS52S0301000_46.l1;
        if (function1 != null) {
            function1.invoke(2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive gold success, aid=");
        Aweme aweme2 = ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).g;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        sb.append(str);
        ALog.i("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS52S0301000_46 aLambdaS52S0301000_46, Object obj) {
        int i;
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS52S0301000_46.l0;
        User userLJFF = c2184761AVr.LJFF();
        Intrinsics.checkNotNull(userLJFF);
        String uid = userLJFF.getUid();
        if (uid == null) {
            uid = "";
        }
        goldInteractionBaseViewModel.fl1(aweme, c2184761AVr, uid, true, 1);
        ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).b.postValue(Boolean.FALSE);
        C2184761AVr c2184761AVr2 = (C2184761AVr) aLambdaS52S0301000_46.l0;
        int i2 = aLambdaS52S0301000_46.i3;
        int i3 = 4;
        if (i2 == 0) {
            i = 3;
        } else if (i2 == 1) {
            i = 4;
        } else {
            i = 5;
        }
        c2184761AVr2.LJIIIIZZ(i);
        Function1 function1 = (Function1) aLambdaS52S0301000_46.l1;
        if (function1 != null) {
            int i4 = aLambdaS52S0301000_46.i3;
            if (i4 == 0) {
                i3 = 3;
            } else if (i4 != 1) {
                i3 = 5;
            }
            function1.invoke(Integer.valueOf(i3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS52S0301000_46 aLambdaS52S0301000_46, Object obj) {
        String aid;
        String authorUid;
        Throwable th = (Throwable) obj;
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS52S0301000_46.l0;
        User userLJFF = c2184761AVr.LJFF();
        Intrinsics.checkNotNull(userLJFF);
        String uid = userLJFF.getUid();
        if (uid == null) {
            uid = "";
        }
        goldInteractionBaseViewModel.el1(aweme, c2184761AVr, uid, true, 1);
        ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).b.postValue(Boolean.FALSE);
        Function1 function1 = (Function1) aLambdaS52S0301000_46.l1;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(aLambdaS52S0301000_46.i3));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        if (!(th instanceof LuckyCatRequestException)) {
            Aweme aweme2 = ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).g;
            String uid2 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Aweme aweme3 = ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).g;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            } else {
                authorUid = null;
            }
            User userLJFF2 = ((C2184761AVr) aLambdaS52S0301000_46.l0).LJFF();
            if (userLJFF2 != null) {
                uid2 = userLJFF2.getUid();
            }
            String currentUserId = ((GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2).getCurrentUserId();
            GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = (GoldInteractionBaseViewModel) aLambdaS52S0301000_46.l2;
            goldInteractionBaseViewModel2.getClass();
            C1AWD.LIZIZ(aid, authorUid, uid2, currentUserId, "return_gold_coins", goldInteractionBaseViewModel2 instanceof C2184731AVo);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ee A[PHI: r22
      0x01ee: PHI (r22v2 java.lang.String) = (r22v1 java.lang.String), (r22v4 java.lang.String) binds: [B:123:0x01eb, B:111:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158 A[PHI: r11
      0x0158: PHI (r11v8 java.util.List<java.lang.String>) = 
      (r11v7 java.util.List<java.lang.String>)
      (r11v13 java.util.List<java.lang.String>)
      (r11v13 java.util.List<java.lang.String>)
      (r11v13 java.util.List<java.lang.String>)
     binds: [B:91:0x0155, B:58:0x00e1, B:66:0x00fa, B:64:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r18v1, types: [X.0eRG] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.0eRG] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS52S0301000_46 r25, java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS52S0301000_46.invoke$1(kotlin.jvm.internal.ALambdaS52S0301000_46, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0301000_46 aLambdaS52S0301000_46, Object obj) throws JSONException, Resources.NotFoundException {
        String avatarId;
        String json;
        Long uid;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ2;
        String key;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2187091Abw.LIZJ(zBooleanValue, ((ProfileNaviState) aLambdaS52S0301000_46.l1).isFirstCreate());
        if (zBooleanValue) {
            ProfileNaviViewModel naviViewModel = ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).getNaviViewModel();
            String json2 = GsonProtectorUtils.toJson(new Gson(), new ProfileNaviFeatureModel((ArrayList) aLambdaS52S0301000_46.l0));
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            ProfileNaviUserConfigUpdaterResponse userConfig = ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).getEditorViewModel().Yk1((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).getUserConfig();
            if (userConfig != null) {
                avatarId = userConfig.LJJLIIIJLJLI();
            } else {
                avatarId = null;
            }
            naviViewModel.getClass();
            ProfileNaviState profileNaviState = (ProfileNaviState) naviViewModel.getState();
            ProfileNaviUserConfigureModel selfUserConfig = profileNaviState.getSelfUserConfig();
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (interfaceC2186311AagLIZJ2 = c2187041Abr.LIZJ()) != null && (key = interfaceC2186311AagLIZJ2.getKey()) != null) {
                json = GsonProtectorUtils.toJson(new Gson(), new EmotionData(key));
            } else {
                json = null;
            }
            if (avatarId == null) {
                if (selfUserConfig != null) {
                    avatarId = selfUserConfig.getAvatarId();
                } else {
                    avatarId = null;
                }
            }
            if (selfUserConfig != null) {
                uid = selfUserConfig.getUid();
            } else {
                uid = null;
            }
            profileNaviState.setSelfUserConfig(new ProfileNaviUserConfigureModel(uid, avatarId, json2, json));
            int i = aLambdaS52S0301000_46.i3;
            if (i != 0 && i != 1) {
                if (i == 2) {
                    ProfileNaviMultipleRolesViewModel.hl1((ProfileNaviMultipleRolesViewModel) ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).w.getValue(), null, null, true, 3);
                }
            } else {
                ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2;
                ProfileNaviEditorViewModel editorViewModel = profileNaviEditorFragment.getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity = profileNaviEditorFragment.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                String customBgmId = editorViewModel.Yk1(fragmentActivityRequireActivity).getCustomBgmId();
                try {
                    C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
                    if (c2187041Abr2 != null && (interfaceC2186311AagLIZJ = c2187041Abr2.LIZJ()) != null) {
                        customBgmId = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(interfaceC2186311AagLIZJ.LIZ().getSdk_extra()), "clonex"), "music_id");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ed.pro116", "sebgm", "java/lang/Exception", ProfileManager.VERSION);
                }
                profileNaviEditorFragment.xV().ll1(customBgmId);
                ProfileNaviEditorFragment profileNaviEditorFragment2 = (ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2;
                ProfileNaviEditorViewModel editorViewModel2 = profileNaviEditorFragment2.getEditorViewModel();
                FragmentActivity fragmentActivityRequireActivity2 = profileNaviEditorFragment2.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                ProfileNaviEditorState profileNaviEditorStateYk1 = editorViewModel2.Yk1(fragmentActivityRequireActivity2);
                String necessaryEffects = profileNaviEditorStateYk1.getNecessaryEffects();
                C2187041Abr c2187041Abr3 = C2186741AbN.LIZJ;
                if (necessaryEffects != null && necessaryEffects.length() != 0 && c2187041Abr3 != null) {
                    ArrayList arrayList = new ArrayList();
                    Collection<InterfaceC2186311Aag> collectionValues = c2187041Abr3.LIZIZ.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Iterator<T> it = collectionValues.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC2186101AaL) it.next()).getKey());
                    }
                    Collection<C2186131AaO> collectionValues2 = c2187041Abr3.LIZJ.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                    Iterator<T> it2 = collectionValues2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C2186131AaO) it2.next()).LIZ);
                    }
                    Collection<C2187141Ac1> collectionValues3 = c2187041Abr3.LIZLLL.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                    Iterator<T> it3 = collectionValues3.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((C2187141Ac1) it3.next()).LIZ);
                    }
                    Iterator it4 = StringsKt__StringsKt.split$default((CharSequence) necessaryEffects, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (!arrayList.contains(it4.next())) {
                            String necessaryToast = profileNaviEditorStateYk1.getNecessaryToast();
                            Context contextRequireContext = profileNaviEditorFragment2.requireContext();
                            if (necessaryToast == null || necessaryToast.length() == 0) {
                                necessaryToast = profileNaviEditorFragment2.getResources().getString(R.string.__res_0x7f1122f3);
                            }
                            CreativeStyleToastFactory.LIZJ(contextRequireContext, necessaryToast);
                        }
                    }
                }
                ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).xV().il1();
                Context contextRequireContext2 = ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                C2186711AbK.LIZ(contextRequireContext2);
                final ProfileNaviEditorFragment profileNaviEditorFragment3 = (ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2;
                final ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(profileNaviEditorFragment3, 106);
                NaviRenderView naviRenderView = (NaviRenderView) profileNaviEditorFragment3._$_findCachedViewById(R.id._4qb_res_0x7f0ac73b);
                if (naviRenderView != null) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(naviRenderView.getMeasuredWidth(), naviRenderView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    C1671700tUj.LIZ(naviRenderView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new InterfaceC1671720tUl() { // from class: X.1Ab7
                        @Override // X.InterfaceC1671720tUl
                        public final void onFailure() {
                            ImageView imageView = (ImageView) profileNaviEditorFragment3._$_findCachedViewById(R.id._4qc_res_0x7f0ac73c);
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            aLambdaS877S0100000_46.invoke();
                        }

                        @Override // X.InterfaceC1671720tUl
                        public final void onSuccess() {
                            ImageView imageView = (ImageView) profileNaviEditorFragment3._$_findCachedViewById(R.id._4qc_res_0x7f0ac73c);
                            if (imageView != null) {
                                imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            }
                            ImageView imageView2 = (ImageView) profileNaviEditorFragment3._$_findCachedViewById(R.id._4qc_res_0x7f0ac73c);
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                            }
                            aLambdaS877S0100000_46.invoke();
                        }
                    });
                }
            }
        } else {
            TextView textView = (TextView) ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2)._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2).getResources(), R.color.__res_0x7f061619));
            }
        }
        TextView textView2 = (TextView) ((ProfileNaviEditorFragment) aLambdaS52S0301000_46.l2)._$_findCachedViewById(R.id.ry__res_0x7f0a7690);
        if (textView2 != null) {
            textView2.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0301000_46(C2193441AmB c2193441AmB, MDLunaDataSource mDLunaDataSource, DspPlaylist dspPlaylist, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c2193441AmB;
        this.l0 = mDLunaDataSource;
        this.l1 = dspPlaylist;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS52S0301000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, GoldInteractionBaseViewModel goldInteractionBaseViewModel2, C2184761AVr c2184761AVr, int i, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = goldInteractionBaseViewModel;
        this.l0 = goldInteractionBaseViewModel2;
        this.i3 = c2184761AVr;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS52S0301000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, GoldInteractionBaseViewModel goldInteractionBaseViewModel2, C2184761AVr c2184761AVr, Function1<? super Integer, Unit> function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = goldInteractionBaseViewModel;
        this.l0 = goldInteractionBaseViewModel2;
        this.l1 = c2184761AVr;
        this.i3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS52S0301000_46(ProfileNaviState profileNaviState, ProfileNaviState profileNaviState2, ProfileNaviEditorFragment profileNaviEditorFragment, ArrayList<ProfileNaviFeatureDataModel> arrayList, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviState;
        this.l2 = profileNaviState2;
        this.l0 = profileNaviEditorFragment;
        this.i3 = arrayList;
    }
}
