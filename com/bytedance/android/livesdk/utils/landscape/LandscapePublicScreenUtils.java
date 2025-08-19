package com.bytedance.android.livesdk.utils.landscape;

/* loaded from: classes50.dex */
public final class LandscapePublicScreenUtils {
    public static final LandscapePublicScreenUtils LIZ = new LandscapePublicScreenUtils();

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae A[PHI: r2
      0x00ae: PHI (r2v2 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v1 boolean), (r2v3 boolean) binds: [B:31:0x0075, B:33:0x007b, B:35:0x0082, B:40:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isEnableLandscapeChat(com.bytedance.android.livesdkapi.depend.model.live.IRoom r6) {
        /*
            if (r6 == 0) goto Lb6
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r6.getRoomAuthStatus()
        L6:
            r5 = 0
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r6.getRoomAuthStatus()
            boolean r0 = r0.isEnableLandscapeChat()
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r6.getRoomAuthStatus()
            boolean r0 = r0.isEnableChat()
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.LIZ
            r0.getClass()
            boolean r0 = r6.isMediaRoom()
            if (r0 == 0) goto Lb4
            boolean r0 = r6.replay()
            if (r0 == 0) goto Lb4
            int r1 = r6.getStatus()
            r0 = 2
            if (r1 != r0) goto Lb4
            java.lang.String r0 = r6.getVid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r3 = 0
            if (r0 == 0) goto Lb2
            long r1 = r6.getStreamCloseTime()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto Lb2
            r2 = 0
        L4a:
            com.bytedance.android.livesdkapi.depend.model.live.IReplayInfo r0 = r6.getReplayInfo()
            if (r0 == 0) goto L71
            java.lang.String r0 = r6.getVid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L70
            com.bytedance.android.livesdkapi.depend.model.live.IReplayInfo r0 = r6.getReplayInfo()
            java.lang.String r0 = r0.getReplayUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L70
            long r1 = r6.getStreamCloseTime()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lb4
        L70:
            r2 = 1
        L71:
            boolean r0 = r6.isMediaRoom()
            if (r0 == 0) goto Lae
            boolean r0 = r6.replay()
            if (r0 == 0) goto Lae
            int r1 = r6.getStatus()
            r0 = 4
            if (r1 != r0) goto Lae
            java.lang.String r0 = r6.getVid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8f
            r2 = 1
        L8f:
            com.bytedance.android.livesdkapi.depend.model.live.IReplayInfo r0 = r6.getReplayInfo()
            if (r0 == 0) goto Lae
            java.lang.String r0 = r6.getVid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdkapi.depend.model.live.IReplayInfo r0 = r6.getReplayInfo()
            java.lang.String r0 = r0.getReplayUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb0
        Lad:
            return r5
        Lae:
            if (r2 != 0) goto Lad
        Lb0:
            r5 = 1
            return r5
        Lb2:
            r2 = 1
            goto L4a
        Lb4:
            r2 = 0
            goto L71
        Lb6:
            r0 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.isEnableLandscapeChat(com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[PHI: r2
      0x0069: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean) binds: [B:34:0x0066, B:8:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b A[ORIG_RETURN, RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isSpiltMode(boolean r7, com.bytedance.android.livesdkapi.depend.model.live.IRoom r8) {
        /*
            r6 = 1
            if (r8 == 0) goto L65
            boolean r0 = r8.isMediaRoom()
            if (r0 == 0) goto L65
            r2 = 1
        La:
            boolean r0 = r8.isMergeVSRoom()
            if (r0 == 0) goto L69
            r1 = 1
        L11:
            if (r2 == 0) goto L63
            X.17rS r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.17rS
                static {
                    /*
                        X.17rS r0 = new X.17rS
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.17rS) X.17rS.LIZ X.17rS
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21202717rS.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_media_spilt_mode_enable"
                        java.lang.String r2 = "媒体横屏是否支持分屏"
                        java.lang.Boolean r3 = java.lang.Boolean.TRUE
                        r5 = 1
                        r0 = r6
                        r4 = r3
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21202717rS.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L63
            r5 = 1
        L22:
            if (r1 == 0) goto L61
            X.080D r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.080D
                static {
                    /*
                        X.080D r0 = new X.080D
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.080D) X.080D.LIZ X.080D
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C080D.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "节目横屏是否支持分屏"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_enable_common_landscape_publicscreen"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C080D.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
            com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.LIZ
            r0.getClass()
            if (r8 == 0) goto L61
            boolean r0 = r8.isTemplateEnable()
            if (r0 == 0) goto L61
            X.06Lg r0 = new com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig>() { // from class: X.06Lg
                static {
                    /*
                        X.06Lg r0 = new X.06Lg
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.06Lg) X.06Lg.LIZ X.06Lg
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1634106Lg.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_component_template"
                        java.lang.String r2 = "模版化开关配置"
                        com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig r3 = new com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig
                        r3.<init>()
                        com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig r4 = new com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig
                        r4.<init>()
                        r5 = 1
                        r0 = r6
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1634106Lg.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig r0 = (com.bytedance.android.livesdk.config.LiveTemplateSwitchConfig) r0
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L61
            if (r8 == 0) goto L61
            long r3 = r8.getLandscapeCommentStyle()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L61
            r0 = 1
        L5a:
            if (r7 != 0) goto L6b
            if (r5 != 0) goto L60
            if (r0 == 0) goto L6b
        L60:
            return r6
        L61:
            r0 = 0
            goto L5a
        L63:
            r5 = 0
            goto L22
        L65:
            r2 = 0
            if (r8 == 0) goto L69
            goto La
        L69:
            r1 = 0
            goto L11
        L6b:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.isSpiltMode(boolean, com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }
}
