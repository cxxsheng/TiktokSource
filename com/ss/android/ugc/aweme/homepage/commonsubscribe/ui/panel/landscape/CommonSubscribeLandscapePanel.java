package com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape;

import X.AbstractC841160WsR;
import X.C05E5;
import X.C0FUK;
import X.C0FUP;
import X.C0FUQ;
import X.C0FUU;
import X.C0FUV;
import X.C0FUX;
import X.C389580F9d;
import X.C394760FTb;
import X.C395160FUp;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS700S0100000_8;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.OnlyCardPopPanelPresenter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape.CommonSubscribeLandscapePanel;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape.base.SideSheetDialog;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape.base.SideSheetPanelFragment;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribePanelViewModel;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public final class CommonSubscribeLandscapePanel extends SideSheetPanelFragment implements C0FUX {
    public C0FUQ panelContext;
    public C0FUV panelParams;
    public C0FUP panelPresenter;

    private final BasicPanelHeader createPanelHeader() {
        final Context contextRequireContext = requireContext();
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        final boolean z = c0fuv.LIZLLL;
        return new AbstractC841160WsR(contextRequireContext, z) { // from class: X.0FUT
            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LIZLLL() {
                return LJFF();
            }

            @Override // com.bytedance.dux.panel.header.BasicPanelHeader
            public final View LJ() {
                return LJFF();
            }

            public final View LJFF() {
                ServiceAccount serviceAccount;
                Integer numValueOf;
                ServiceAccount serviceAccount2;
                C0FUV c0fuv2 = null;
                View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, this.LIZ), R.layout.__res_0x7f0d1542, null);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon);
                DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
                DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._25__res_0x7f0abd21);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
                if (smartImageView != null) {
                    C395020FUb c395020FUb = C395020FUb.LIZ;
                    C0FUV c0fuv3 = this.LJII.panelParams;
                    if (c0fuv3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                        c0fuv3 = null;
                    }
                    SubscribePop subscribePop = c0fuv3.LIZ;
                    if (subscribePop != null && (serviceAccount2 = subscribePop.getServiceAccount()) != null) {
                        numValueOf = Integer.valueOf(serviceAccount2.getServiceAccountIconType());
                    } else {
                        numValueOf = null;
                    }
                    c395020FUb.getClass();
                    C395020FUb.LJ(smartImageView, numValueOf);
                }
                C0FUV c0fuv4 = this.LJII.panelParams;
                if (c0fuv4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                    c0fuv4 = null;
                }
                SubscribePop subscribePop2 = c0fuv4.LIZ;
                if (subscribePop2 != null && (serviceAccount = subscribePop2.getServiceAccount()) != null) {
                    CommonSubscribeLandscapePanel commonSubscribeLandscapePanel = this.LJII;
                    if (smartImageView != null) {
                        C395020FUb c395020FUb2 = C395020FUb.LIZ;
                        boolean z2 = this.LIZIZ;
                        c395020FUb2.getClass();
                        C395020FUb.LJFF(smartImageView, z2);
                        C395020FUb c395020FUb3 = C395020FUb.LIZ;
                        String iconUrl = serviceAccount.getIconUrl();
                        C0FUV c0fuv5 = commonSubscribeLandscapePanel.panelParams;
                        if (c0fuv5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                        } else {
                            c0fuv2 = c0fuv5;
                        }
                        c0fuv2.getClass();
                        c395020FUb3.getClass();
                        C395020FUb.LIZJ(smartImageView, iconUrl, "common_subscribe_popup");
                    }
                    if (duxTextView != null) {
                        duxTextView.setText(serviceAccount.getName());
                    }
                }
                if (!this.LIZIZ) {
                    if (duxTextView != null) {
                        C395020FUb.LIZ.getClass();
                        C395020FUb.LIZ(duxTextView);
                    }
                    if (duxTextView2 != null) {
                        C395020FUb.LIZ.getClass();
                        C395020FUb.LIZ(duxTextView2);
                    }
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this.LJII, 2319));
                }
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireContext, z, 4, 0);
                Intrinsics.checkNotNull(contextRequireContext);
            }
        };
    }

    private final void adaptRoundedScreen() {
        View viewFindViewById;
        SideSheetDialog sideSheetDialog;
        FrameLayout sideSheet;
        ViewGroup.LayoutParams layoutParams;
        int i;
        Dialog dialog = getDialog();
        if ((dialog instanceof SideSheetDialog) && (sideSheetDialog = (SideSheetDialog) dialog) != null && (sideSheet = sideSheetDialog.getSideSheet()) != null && (layoutParams = sideSheet.getLayoutParams()) != null && (i = layoutParams.width) > 0) {
            float f = C0FUK.LIZ;
            int i2 = C0FUK.LIZLLL;
            ViewGroup.LayoutParams layoutParams2 = sideSheet.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = i + i2;
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.klj)) != null) {
            int paddingLeft = viewFindViewById.getPaddingLeft();
            int paddingTop = viewFindViewById.getPaddingTop();
            int paddingRight = viewFindViewById.getPaddingRight();
            float f2 = C0FUK.LIZ;
            viewFindViewById.setPadding(paddingLeft, paddingTop, paddingRight + C0FUK.LIZLLL, viewFindViewById.getPaddingBottom());
        }
    }

    private final void observeViewModel() {
        C0FUQ c0fuq = this.panelContext;
        C0FUQ c0fuq2 = null;
        if (c0fuq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            c0fuq = null;
        }
        Fragment fragmentLIZIZ = c0fuq.LIZIZ();
        C0FUQ c0fuq3 = this.panelContext;
        if (c0fuq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            c0fuq3 = null;
        }
        c0fuq3.LIZJ().Zk1().observe(fragmentLIZIZ, new C05E5(new ALambdaS892S0100000_8(this, 176)));
        C0FUQ c0fuq4 = this.panelContext;
        if (c0fuq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
        } else {
            c0fuq2 = c0fuq4;
        }
        c0fuq2.LIZJ().Yk1().observe(fragmentLIZIZ, new C05E5(new ALambdaS892S0100000_8(this, 177)));
    }

    private final void initPanel() {
        ServiceAccount serviceAccountClone;
        boolean z;
        C0FUU c0fuu;
        ServiceAccount serviceAccount;
        C0FUQ c0fuq = new C0FUQ();
        Intrinsics.checkNotNullParameter(this, "<set-?>");
        c0fuq.LIZ = this;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c0fuq.LIZIZ = fragmentActivityRequireActivity;
        CommonSubscribePanelViewModel commonSubscribePanelViewModel = (CommonSubscribePanelViewModel) new ViewModelProvider(c0fuq.LIZIZ()).get(CommonSubscribePanelViewModel.class);
        Intrinsics.checkNotNullParameter(commonSubscribePanelViewModel, "<set-?>");
        c0fuq.LIZJ = commonSubscribePanelViewModel;
        this.panelContext = c0fuq;
        C0FUV c0fuv = this.panelParams;
        C0FUV c0fuv2 = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        C0FUV c0fuv3 = this.panelParams;
        if (c0fuv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv3 = null;
        }
        SubscribePop subscribePop = c0fuv3.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            serviceAccountClone = serviceAccount.clone();
        } else {
            serviceAccountClone = null;
        }
        c0fuv.LIZIZ = serviceAccountClone;
        C0FUV c0fuv4 = this.panelParams;
        if (c0fuv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv4 = null;
        }
        C0FUV c0fuv5 = this.panelParams;
        if (c0fuv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv5 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask = c0fuv5.LIZJ;
        if (commonSubscribePanelTask != null && (c0fuu = commonSubscribePanelTask.LIZIZ) != null) {
            z = c0fuu.LIZJ;
        } else {
            z = true;
        }
        c0fuv4.LIZLLL = z;
        C0FUQ c0fuq2 = this.panelContext;
        if (c0fuq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            c0fuq2 = null;
        }
        C0FUV c0fuv6 = this.panelParams;
        if (c0fuv6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
        } else {
            c0fuv2 = c0fuv6;
        }
        this.panelPresenter = new OnlyCardPopPanelPresenter(c0fuq2, c0fuv2);
    }

    public final void mobMsgNoticePopClick() {
        ServiceAccount serviceAccount;
        String str;
        C0FUU c0fuu;
        Subcategory subcategory;
        SubscribeChannel subscribeChannel;
        String str2;
        String str3;
        List<SubscribeChannel> channelList;
        Object next;
        Object next2;
        C0FUV c0fuv = this.panelParams;
        Map<String, Object> map = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        ServiceAccount serviceAccount2 = c0fuv.LIZIZ;
        C0FUQ c0fuq = this.panelContext;
        if (c0fuq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContext");
            c0fuq = null;
        }
        if (c0fuq.LIZJ().Yk1().getValue() == null) {
            serviceAccount = serviceAccount2;
        } else {
            C0FUV c0fuv2 = this.panelParams;
            if (c0fuv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv2 = null;
            }
            SubscribePop subscribePop = c0fuv2.LIZ;
            if (subscribePop != null) {
                serviceAccount = subscribePop.getServiceAccount();
            } else {
                serviceAccount = null;
            }
        }
        if (serviceAccount2 != null && serviceAccount != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            List<Subcategory> subcategoryList = serviceAccount.getSubcategoryList();
            if (subcategoryList != null) {
                for (Subcategory subcategory2 : subcategoryList) {
                    List<Subcategory> subcategoryList2 = serviceAccount2.getSubcategoryList();
                    if (subcategoryList2 != null) {
                        Iterator<T> it = subcategoryList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(((Subcategory) next2).getId(), subcategory2.getId())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        subcategory = (Subcategory) next2;
                    } else {
                        subcategory = null;
                    }
                    List<SubscribeChannel> channelList2 = subcategory2.getChannelList();
                    if (channelList2 != null) {
                        for (SubscribeChannel subscribeChannel2 : channelList2) {
                            if (subcategory != null && (channelList = subcategory.getChannelList()) != null) {
                                Iterator<T> it2 = channelList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((SubscribeChannel) next).getId(), subscribeChannel2.getId())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                subscribeChannel = (SubscribeChannel) next;
                            } else {
                                subscribeChannel = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(subcategory2.getId());
                            sb.append('_');
                            sb.append(subscribeChannel2.getId());
                            String strRelease = StringBuilderCache.release(sb);
                            if (C394760FTb.LIZLLL(subscribeChannel2)) {
                                str2 = "confirm";
                            } else {
                                str2 = "cancel";
                            }
                            linkedHashMap.put(strRelease, str2);
                            if (C394760FTb.LIZLLL(subscribeChannel2) == C394760FTb.LIZLLL(subscribeChannel)) {
                                str3 = "hold";
                            } else {
                                str3 = "change";
                            }
                            linkedHashMap2.put(strRelease, str3);
                        }
                    }
                }
            }
            C0FUV c0fuv3 = this.panelParams;
            if (c0fuv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv3 = null;
            }
            String str4 = c0fuv3.LJ;
            C0FUV c0fuv4 = this.panelParams;
            if (c0fuv4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv4 = null;
            }
            CommonSubscribePanelTask commonSubscribePanelTask = c0fuv4.LIZJ;
            if (commonSubscribePanelTask != null) {
                str = commonSubscribePanelTask.LIZ;
            } else {
                str = null;
            }
            C0FUV c0fuv5 = this.panelParams;
            if (c0fuv5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv5 = null;
            }
            CommonSubscribePanelTask commonSubscribePanelTask2 = c0fuv5.LIZJ;
            if (commonSubscribePanelTask2 != null && (c0fuu = commonSubscribePanelTask2.LIZIZ) != null) {
                map = c0fuu.LIZLLL;
            }
            C389580F9d.LIZ(serviceAccount.getId(), serviceAccount.getName(), str4, linkedHashMap, linkedHashMap2, str, map);
        }
    }

    @Override // X.C0FUX
    public void init(C0FUV c0fuv) {
        if (c0fuv != null) {
            this.panelParams = c0fuv;
        }
    }

    @Override // X.C0FUX
    public void dismiss(String str) {
        if (str != null) {
            C0FUV c0fuv = this.panelParams;
            if (c0fuv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv = null;
            }
            c0fuv.getClass();
            c0fuv.LJFF = str;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.panelParams == null) {
            return;
        }
        initPanel();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.panelParams == null) {
            dismiss();
            return;
        }
        setPanelHeader(createPanelHeader());
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        setAutoSwitchDayNight(c0fuv.LIZLLL);
        setOutsideClickListener(new ACListenerS40S0100000_2(this, 2320));
        setOnDialogBackPressCallback(new ALambdaS839S0100000_8(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        setOnDismissListener(new ADListenerS700S0100000_8(this, 4));
    }

    @Override // X.C0FUX
    public String showPanel(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.panelParams == null) {
            return "panelParams 未初始化";
        }
        if (fragmentManager == null) {
            return "fragmentManager 为空";
        }
        try {
            show(fragmentManager, tag);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.pa.lan.com261", "span", "java/lang/Exception", ProfileManager.VERSION);
            return "show 方法 crash";
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        long jLongValue;
        String id;
        String name;
        String str;
        Map<String, Object> map;
        String str2;
        C0FUU c0fuu;
        ServiceAccount serviceAccount;
        ServiceAccount serviceAccount2;
        C0FUU c0fuu2;
        Long l;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        adaptRoundedScreen();
        observeViewModel();
        C0FUP c0fup = this.panelPresenter;
        Integer numValueOf = null;
        if (c0fup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelPresenter");
            c0fup = null;
        }
        c0fup.LIZIZ(view);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0FUV c0fuv = this.panelParams;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask = c0fuv.LIZJ;
        if (commonSubscribePanelTask != null && (c0fuu2 = commonSubscribePanelTask.LIZIZ) != null && (l = c0fuu2.LJFF) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jElapsedRealtime - jLongValue;
        C0FUV c0fuv2 = this.panelParams;
        if (c0fuv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv2 = null;
        }
        SubscribePop subscribePop = c0fuv2.LIZ;
        if (subscribePop != null && (serviceAccount2 = subscribePop.getServiceAccount()) != null) {
            id = serviceAccount2.getId();
        } else {
            id = null;
        }
        C0FUV c0fuv3 = this.panelParams;
        if (c0fuv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv3 = null;
        }
        SubscribePop subscribePop2 = c0fuv3.LIZ;
        if (subscribePop2 != null && (serviceAccount = subscribePop2.getServiceAccount()) != null) {
            name = serviceAccount.getName();
        } else {
            name = null;
        }
        C0FUV c0fuv4 = this.panelParams;
        if (c0fuv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv4 = null;
        }
        String str3 = c0fuv4.LJ;
        C0FUV c0fuv5 = this.panelParams;
        if (c0fuv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv5 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask2 = c0fuv5.LIZJ;
        if (commonSubscribePanelTask2 != null) {
            str = commonSubscribePanelTask2.LIZ;
        } else {
            str = null;
        }
        Long lValueOf = Long.valueOf(j);
        C0FUV c0fuv6 = this.panelParams;
        if (c0fuv6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv6 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask3 = c0fuv6.LIZJ;
        if (commonSubscribePanelTask3 != null && (c0fuu = commonSubscribePanelTask3.LIZIZ) != null) {
            map = c0fuu.LIZLLL;
        } else {
            map = null;
        }
        C389580F9d.LIZIZ(id, name, str3, str, lValueOf, map);
        C0FUV c0fuv7 = this.panelParams;
        if (c0fuv7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv7 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask4 = c0fuv7.LIZJ;
        if (commonSubscribePanelTask4 != null) {
            str2 = commonSubscribePanelTask4.LIZ;
        } else {
            str2 = null;
        }
        C0FUV c0fuv8 = this.panelParams;
        if (c0fuv8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv8 = null;
        }
        SubscribePop subscribePop3 = c0fuv8.LIZ;
        if (subscribePop3 != null) {
            numValueOf = Integer.valueOf(subscribePop3.getPopType());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pop_id", str2);
        jSONObject.put("pop_type", numValueOf);
        C395160FUp.LIZ("subscribe_pop_show", jSONObject);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0FUP c0fup = this.panelPresenter;
        if (c0fup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelPresenter");
            c0fup = null;
        }
        return inflater.inflate(c0fup.LIZ(), viewGroup);
    }
}
