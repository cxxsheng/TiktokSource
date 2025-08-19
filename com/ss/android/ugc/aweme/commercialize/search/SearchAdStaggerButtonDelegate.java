package com.ss.android.ugc.aweme.commercialize.search;

import X.C0YUH;
import X.C0YUJ;
import X.C0YUO;
import X.C1678590tfq;
import X.C1972707hK;
import X.C785490Ukq;
import X.C867520Xtr;
import X.InterfaceC867510Xtq;
import X.InterfaceC894340Yw1;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdDCOptimizationAB;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchOutflowAppInfoStyle;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdStaggerButtonDelegate implements InterfaceC867510Xtq {
    public C0YUH LIZ;
    public FrameLayout LIZIZ;
    public DmtTextView LIZJ;
    public C0YUJ LIZLLL;
    public JSONObject LJ;
    public Function0<Unit> LJFF = AFLambdaS319S0000000_21.get$arr$(46);
    public boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    @Override // X.InterfaceC867510Xtq
    public final void LIZ(View itemView, JSONObject jSONObject, final Aweme aweme, C867520Xtr c867520Xtr, boolean z, Function0 onButtonClick) throws JSONException {
        PkgInfos pkgInfos;
        View view;
        PkgInfos pkgInfos2;
        MentionTextView mentionTextView;
        Context context;
        View view2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int i;
        String fontColor;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle;
        String backgroundColor;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle2;
        DmtTextView dmtTextView;
        final Context context2;
        SearchData searchAdData;
        Context context3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context context4;
        AdEventData adEventData;
        String searchDoubleColumnTemplateUrl;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Context context5;
        C0YUH c0yuh;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        this.LIZLLL = c867520Xtr;
        this.LJ = jSONObject;
        this.LJFF = onButtonClick;
        this.LJI = z;
        String buttonText = null;
        boolean z2 = false;
        if (this.LIZ == null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yn);
            if (viewStub != null) {
                c0yuh = new C0YUH(viewStub);
            } else {
                c0yuh = null;
            }
            this.LIZ = c0yuh;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            pkgInfos = awemeRawAdLIZIZ.getPkgInfos();
        } else {
            pkgInfos = null;
        }
        int i2 = 0;
        String str = "";
        if (pkgInfos == null) {
            C0YUH c0yuh2 = this.LIZ;
            if (c0yuh2 != null) {
                c0yuh2.LIZ(false);
            }
        } else {
            C0YUH c0yuh3 = this.LIZ;
            if (c0yuh3 != null) {
                c0yuh3.LIZ(true);
            }
            C0YUH c0yuh4 = this.LIZ;
            if (c0yuh4 != null) {
                String strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = "c.s.a.u.aw.com1.sea.con4.sea181";
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null && (pkgInfos2 = awemeRawAdLIZIZ2.getPkgInfos()) != null && (mentionTextView = c0yuh4.LIZ) != null && (context = mentionTextView.getContext()) != null && (view2 = c0yuh4.LIZLLL) != null) {
                    view2.setVisibility(0);
                    try {
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ3 != null && (searchOutflowAppInfoStyle2 = awemeRawAdLIZIZ3.getSearchOutflowAppInfoStyle()) != null) {
                            backgroundColor = searchOutflowAppInfoStyle2.getBackgroundColor();
                        } else {
                            backgroundColor = null;
                        }
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.con4.sea181", "biaw", "java/lang/Exception", ProfileManager.VERSION);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                    }
                    view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    try {
                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ4 != null && (searchOutflowAppInfoStyle = awemeRawAdLIZIZ4.getSearchOutflowAppInfoStyle()) != null) {
                            fontColor = searchOutflowAppInfoStyle.getFontColor();
                        } else {
                            fontColor = null;
                        }
                        strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor);
                        i = strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, strCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "biaw", "java/lang/Exception", ProfileManager.VERSION);
                        i = -1;
                    }
                    MentionTextView mentionTextView2 = c0yuh4.LIZ;
                    if (mentionTextView2 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        C0YUO.LIZJ(spannableStringBuilder, pkgInfos2, "", "");
                        mentionTextView2.setText(spannableStringBuilder);
                    }
                    MentionTextView mentionTextView3 = c0yuh4.LIZIZ;
                    if (mentionTextView3 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        String string = context.getString(R.string.__res_0x7f11b690);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C0YUO.LJFF(spannableStringBuilder2, pkgInfos2, string, "");
                        mentionTextView3.setText(spannableStringBuilder2);
                    }
                    MentionTextView mentionTextView4 = c0yuh4.LIZ;
                    if (mentionTextView4 != null) {
                        mentionTextView4.setTextColor(i);
                    }
                    MentionTextView mentionTextView5 = c0yuh4.LIZIZ;
                    if (mentionTextView5 != null) {
                        mentionTextView5.setTextColor(i);
                    }
                    MentionTextView mentionTextView6 = c0yuh4.LIZJ;
                    if (mentionTextView6 != null) {
                        mentionTextView6.setTextColor(i);
                    }
                    MentionTextView mentionTextView7 = c0yuh4.LIZJ;
                    if (mentionTextView7 != null) {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        C0YUO.LIZLLL(spannableStringBuilder3, context, AwemeRawAdExtensions.LIZIZ(aweme), pkgInfos2, i, -1, true, false);
                        mentionTextView7.setText(spannableStringBuilder3);
                    }
                    MentionTextView mentionTextView8 = c0yuh4.LIZJ;
                    if (mentionTextView8 != null) {
                        mentionTextView8.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                }
            }
            C0YUH c0yuh5 = this.LIZ;
            if (c0yuh5 != null && (view = c0yuh5.LIZLLL) != null) {
                SearchViewCheckShowService.LJI().LIZLLL(view, new Runnable() { // from class: X.0YSL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
                        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                        c19818112ZcLJ.LJIIIZ();
                    }
                });
            }
        }
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.LIZJ;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        if (((C785490Ukq) SearchAdDCOptimizationAB.LIZIZ.getValue()).LIZIZ() && this.LIZLLL != null) {
            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ5 != null) {
                searchDoubleColumnTemplateUrl = awemeRawAdLIZIZ5.getSearchDoubleColumnTemplateUrl();
            } else {
                searchDoubleColumnTemplateUrl = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(searchDoubleColumnTemplateUrl)) {
                if (this.LIZIZ == null) {
                    FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w1j);
                    this.LIZIZ = frameLayout2;
                    if (!this.LJI) {
                        if (frameLayout2 != null) {
                            layoutParams2 = frameLayout2.getLayoutParams();
                        } else {
                            layoutParams2 = null;
                        }
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            FrameLayout frameLayout3 = this.LIZIZ;
                            if (frameLayout3 != null) {
                                context5 = frameLayout3.getContext();
                            } else {
                                context5 = null;
                            }
                            marginLayoutParams2.bottomMargin = (int) UIUtils.dip2Px(context5, 8.0f);
                        }
                    }
                }
                FrameLayout frameLayout4 = this.LIZIZ;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(0);
                }
                FrameLayout frameLayout5 = this.LIZIZ;
                if (frameLayout5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout5);
                    Context context6 = frameLayout5.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    SearchAdLynxView searchAdLynxView = new SearchAdLynxView(context6, z2 ? 1 : 0, 6, i2);
                    AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ6 != null) {
                        searchAdLynxView.setCallback(new InterfaceC894340Yw1() { // from class: X.0YUG
                            @Override // X.InterfaceC894340Yw1
                            public final Unit LIZIZ() {
                                return null;
                            }

                            @Override // X.InterfaceC894340Yw1
                            public final Unit loadSuccess() {
                                C0YUJ c0yuj = this.LIZ.LIZLLL;
                                if (c0yuj != null) {
                                    c0yuj.LIZ();
                                    return null;
                                }
                                return null;
                            }

                            @Override // X.InterfaceC894340Yw1
                            public final Unit LIZ(Throwable e3) {
                                Intrinsics.checkNotNullParameter(e3, "e");
                                C0YUJ c0yuj = this.LIZ.LIZLLL;
                                if (c0yuj != null) {
                                    c0yuj.onFail();
                                }
                                C0YUH c0yuh6 = this.LIZ.LIZ;
                                if (c0yuh6 != null) {
                                    c0yuh6.LIZ(false);
                                }
                                FrameLayout frameLayout6 = this.LIZ.LIZIZ;
                                if (frameLayout6 != null) {
                                    frameLayout6.setVisibility(8);
                                    return null;
                                }
                                return null;
                            }
                        });
                        String searchDoubleColumnTemplateUrl2 = awemeRawAdLIZIZ6.getSearchDoubleColumnTemplateUrl();
                        JSONObject jSONObject2 = this.LJ;
                        if (jSONObject2 != null) {
                            JSONObject jSONObject3 = FormatExtensionKtKt.toJSONObject(aweme);
                            String strOptString = jSONObject3.optString("raw_ad_data", "");
                            if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                                try {
                                    JSONObject jSONObject4 = new JSONObject(strOptString);
                                    jSONObject3.remove("raw_ad_data");
                                    jSONObject3.put("raw_ad_data", jSONObject4);
                                } catch (JSONException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.sea.sea290", "con6lyrad", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            jSONObject2.put("aweme_list", new JSONArray((Collection) CollectionsKt__CollectionsKt.arrayListOf(jSONObject3)));
                            jSONObject2.putOpt("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            }
                        }
                        searchAdLynxView.LJJ(aweme, searchDoubleColumnTemplateUrl2, str);
                    }
                    FrameLayout frameLayout6 = this.LIZIZ;
                    if (frameLayout6 != null) {
                        frameLayout6.addView(searchAdLynxView, -1, -1);
                    }
                }
            } else {
                C0YUH c0yuh6 = this.LIZ;
                if (c0yuh6 != null) {
                    c0yuh6.LIZ(false);
                }
                C0YUJ c0yuj = this.LIZLLL;
                if (c0yuj != null) {
                    c0yuj.onFail();
                }
            }
        } else {
            if (this.LIZJ == null) {
                DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w1k);
                GradientDrawable gradientDrawable = new GradientDrawable();
                if (dmtTextView3 != null) {
                    context3 = dmtTextView3.getContext();
                } else {
                    context3 = null;
                }
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(context3, 6.0f));
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06001d);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary);
                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ7 != null && (adEventData = awemeRawAdLIZIZ7.getAdEventData()) != null && adEventData.getEnableCardStrongStyle() == 1) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06011d);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060156);
                }
                gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    dmtTextView3.setBackground(gradientDrawable);
                }
                this.LIZJ = dmtTextView3;
                if (!this.LJI) {
                    if (dmtTextView3 != null) {
                        layoutParams = dmtTextView3.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        FrameLayout frameLayout7 = this.LIZIZ;
                        if (frameLayout7 != null) {
                            context4 = frameLayout7.getContext();
                        } else {
                            context4 = null;
                        }
                        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context4, 8.0f);
                    }
                }
            }
            DmtTextView dmtTextView4 = this.LIZJ;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
            DmtTextView dmtTextView5 = this.LIZJ;
            if (dmtTextView5 != null) {
                AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ8 != null && ((searchAdData = awemeRawAdLIZIZ8.getSearchAdData()) == null || (buttonText = searchAdData.getDoubleColumnText()) == null)) {
                    buttonText = awemeRawAdLIZIZ8.getButtonText();
                }
                dmtTextView5.setText(buttonText);
            }
            DmtTextView dmtTextView6 = this.LIZJ;
            if (dmtTextView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS34S0200000_21(this, aweme, 13));
            }
            final AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ9 != null && (dmtTextView = this.LIZJ) != null && (context2 = dmtTextView.getContext()) != null) {
                AppDownloadServiceDelegate.LJIIL().LJIIJ().bind(context2, hashCode(), new DownloadStatusChangeListener() { // from class: X.0YUE
                    public DownloadModel a;

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onIdle() {
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(awemeRawAdLIZIZ9.getButtonText());
                        }
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFailed(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(context2.getString(R.string.__res_0x7f11733e));
                        }
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFinished(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(context2.getString(R.string.__res_0x7f114dde));
                        }
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onInstalled(DownloadShortInfo shortInfo) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(context2.getString(R.string.__res_0x7f114de1));
                        }
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        this.a = downloadModel;
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadActive(DownloadShortInfo shortInfo, int i3) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i3);
                            sb.append('%');
                            dmtTextView7.setText(StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadPaused(DownloadShortInfo shortInfo, int i3) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        DmtTextView dmtTextView7 = this.b.LIZJ;
                        if (dmtTextView7 != null) {
                            dmtTextView7.setText(context2.getString(R.string.__res_0x7f111f0a));
                        }
                    }
                }, AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(context2, awemeRawAdLIZIZ9));
                DmtTextView dmtTextView7 = this.LIZJ;
                if (dmtTextView7 != null) {
                    dmtTextView7.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YUF
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            AppDownloadServiceDelegate.LJIIL().LJIIJ().unbind(awemeRawAdLIZIZ9.getDownloadUrl(), this.hashCode());
                            DmtTextView dmtTextView8 = this.LIZJ;
                            if (dmtTextView8 != null) {
                                dmtTextView8.removeOnAttachStateChangeListener(this);
                            }
                        }
                    });
                }
            }
        }
        C1678590tfq.LIZIZ(aweme, "show");
    }
}
